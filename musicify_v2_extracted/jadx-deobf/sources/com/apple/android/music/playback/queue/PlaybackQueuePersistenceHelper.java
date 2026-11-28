package com.apple.android.music.playback.queue;

import android.util.AtomicFile;
import com.apple.android.music.playback.player.MediaPlayerContext;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import p603dc.C18088c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PlaybackQueuePersistenceHelper {
    private static final String ITEMS_FILE_NAME = "queue_items";
    private static final String PROPERTIES_FILE_NAME = "queue_properties";
    private static final String TAG = "QueuePersistenceHelper";
    private static final int VERSION = 1;
    private final LocalPlaybackQueueManager playbackQueueManager;
    private final MediaPlayerContext playerContext;

    public PlaybackQueuePersistenceHelper(MediaPlayerContext mediaPlayerContext, LocalPlaybackQueueManager localPlaybackQueueManager) {
        this.playerContext = mediaPlayerContext;
        this.playbackQueueManager = localPlaybackQueueManager;
    }

    private void loadQueueItems(File file) throws Throwable {
        File file2 = new File(file, ITEMS_FILE_NAME);
        file2.exists();
        if (!file2.exists()) {
            return;
        }
        AtomicFile atomicFile = new AtomicFile(file2);
        ObjectInputStream objectInputStream = null;
        try {
            try {
                ObjectInputStream objectInputStream2 = new ObjectInputStream(atomicFile.openRead());
                try {
                    try {
                        if (objectInputStream2.readInt() != 1) {
                            this.playbackQueueManager.onStateLoadError(new IllegalStateException());
                            try {
                                objectInputStream2.close();
                            } catch (IOException unused) {
                            }
                        } else {
                            this.playbackQueueManager.readQueueItems(objectInputStream2);
                            try {
                                objectInputStream2.close();
                            } catch (IOException unused2) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        objectInputStream = objectInputStream2;
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException | ClassNotFoundException e10) {
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException | ClassNotFoundException e11) {
            throw e11;
        }
    }

    private void loadQueueProperties(File file) throws Throwable {
        File file2 = new File(file, PROPERTIES_FILE_NAME);
        if (!file2.exists()) {
            return;
        }
        AtomicFile atomicFile = new AtomicFile(file2);
        ObjectInputStream objectInputStream = null;
        try {
            try {
                ObjectInputStream objectInputStream2 = new ObjectInputStream(atomicFile.openRead());
                try {
                    if (objectInputStream2.readInt() != 1) {
                        this.playbackQueueManager.onStateLoadError(new IllegalStateException());
                        try {
                            objectInputStream2.close();
                        } catch (IOException unused) {
                        }
                    } else {
                        this.playbackQueueManager.readQueueProperties(objectInputStream2);
                        try {
                            objectInputStream2.close();
                        } catch (IOException unused2) {
                        }
                    }
                } catch (IOException e10) {
                } catch (Throwable th2) {
                    th = th2;
                    objectInputStream = objectInputStream2;
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e11) {
            throw e11;
        }
    }

    public void loadState() {
        File playbackQueueStorageDirectory = this.playerContext.getPlaybackQueueStorageDirectory();
        if (playbackQueueStorageDirectory == null || !playbackQueueStorageDirectory.canRead()) {
            C18088c.m24076c(new FileNotFoundException("Invalid directory for playback queue storage"));
            this.playbackQueueManager.onStateLoadCompleted();
            return;
        }
        try {
            loadQueueItems(playbackQueueStorageDirectory);
            loadQueueProperties(playbackQueueStorageDirectory);
            this.playbackQueueManager.onStateLoadCompleted();
        } catch (IOException | ClassNotFoundException e10) {
            this.playbackQueueManager.onStateLoadError(e10);
        }
    }

    public void saveQueueItems() {
        FileOutputStream fileOutputStreamStartWrite;
        File playbackQueueStorageDirectory = this.playerContext.getPlaybackQueueStorageDirectory();
        if (playbackQueueStorageDirectory == null || !playbackQueueStorageDirectory.canWrite()) {
            return;
        }
        AtomicFile atomicFile = new AtomicFile(new File(playbackQueueStorageDirectory, ITEMS_FILE_NAME));
        try {
            fileOutputStreamStartWrite = atomicFile.startWrite();
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStreamStartWrite);
                objectOutputStream.writeInt(1);
                this.playbackQueueManager.writeQueueItems(objectOutputStream);
                objectOutputStream.flush();
                atomicFile.finishWrite(fileOutputStreamStartWrite);
            } catch (IOException unused) {
                atomicFile.failWrite(fileOutputStreamStartWrite);
            }
        } catch (IOException unused2) {
            fileOutputStreamStartWrite = null;
        }
    }

    public void saveQueueProperties() {
        FileOutputStream fileOutputStreamStartWrite;
        File playbackQueueStorageDirectory = this.playerContext.getPlaybackQueueStorageDirectory();
        if (playbackQueueStorageDirectory == null || !playbackQueueStorageDirectory.canWrite()) {
            return;
        }
        AtomicFile atomicFile = new AtomicFile(new File(playbackQueueStorageDirectory, PROPERTIES_FILE_NAME));
        try {
            fileOutputStreamStartWrite = atomicFile.startWrite();
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStreamStartWrite);
                objectOutputStream.writeInt(1);
                this.playbackQueueManager.writeQueueProperties(objectOutputStream);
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
