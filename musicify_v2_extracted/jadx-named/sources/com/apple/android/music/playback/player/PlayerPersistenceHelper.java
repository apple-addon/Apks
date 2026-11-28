package com.apple.android.music.playback.player;

import android.util.AtomicFile;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlayerPersistenceHelper {
    private static final String PROPERTIES_FILE_NAME = "properties";
    private static final String TAG = "PlayerPersistenceHelper";
    private static final long TIMESTAMP_DELTA = 43200000;
    private static final int VERSION = 1;

    public static long loadState(MediaPlayerContext mediaPlayerContext, long j10) throws Throwable {
        File playerStorageDirectory;
        ObjectInputStream objectInputStream;
        Throwable th2;
        if (j10 != -1 && (playerStorageDirectory = mediaPlayerContext.getPlayerStorageDirectory()) != null && playerStorageDirectory.canWrite()) {
            AtomicFile atomicFile = new AtomicFile(new File(playerStorageDirectory, PROPERTIES_FILE_NAME));
            ObjectInputStream objectInputStream2 = null;
            try {
                objectInputStream = new ObjectInputStream(atomicFile.openRead());
                try {
                    if (objectInputStream.readInt() != 1) {
                        try {
                            objectInputStream.close();
                        } catch (IOException unused) {
                        }
                        return -1L;
                    }
                    long j11 = objectInputStream.readLong();
                    if (j11 != j10) {
                        String.format("invalid id: %d", Long.valueOf(j11));
                        try {
                            objectInputStream.close();
                        } catch (IOException unused2) {
                        }
                        return -1L;
                    }
                    long j12 = objectInputStream.readLong();
                    if (System.currentTimeMillis() - objectInputStream.readLong() > TIMESTAMP_DELTA) {
                        try {
                            objectInputStream.close();
                        } catch (IOException unused3) {
                        }
                        return -1L;
                    }
                    try {
                        objectInputStream.close();
                    } catch (IOException unused4) {
                    }
                    return j12;
                } catch (IOException unused5) {
                    objectInputStream2 = objectInputStream;
                    if (objectInputStream2 != null) {
                        try {
                            objectInputStream2.close();
                        } catch (IOException unused6) {
                        }
                    }
                    return -1L;
                } catch (Throwable th3) {
                    th2 = th3;
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException unused7) {
                        }
                    }
                    throw th2;
                }
            } catch (IOException unused8) {
            } catch (Throwable th4) {
                objectInputStream = null;
                th2 = th4;
            }
        }
        return -1L;
    }

    public static void saveState(MediaPlayerContext mediaPlayerContext, long j10, long j11) {
        FileOutputStream fileOutputStreamStartWrite;
        File playerStorageDirectory = mediaPlayerContext.getPlayerStorageDirectory();
        if (playerStorageDirectory == null || !playerStorageDirectory.canWrite()) {
            return;
        }
        AtomicFile atomicFile = new AtomicFile(new File(playerStorageDirectory, PROPERTIES_FILE_NAME));
        try {
            fileOutputStreamStartWrite = atomicFile.startWrite();
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStreamStartWrite);
                objectOutputStream.writeInt(1);
                String.format("saving: %d %d", Long.valueOf(j10), Long.valueOf(j11));
                objectOutputStream.writeLong(j10);
                objectOutputStream.writeLong(j11);
                objectOutputStream.writeLong(System.currentTimeMillis());
                objectOutputStream.flush();
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (IOException unused) {
                atomicFile.failWrite(fileOutputStreamStartWrite);
            }
        } catch (IOException unused2) {
            fileOutputStreamStartWrite = null;
        }
    }
}
