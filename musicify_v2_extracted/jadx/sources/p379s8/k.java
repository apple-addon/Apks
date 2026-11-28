package p379s8;

import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.util.SubscriptionAssetFileProcessor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.nio.channels.FileChannel;
import p080dc.c;
import p398t8.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f75499a = 0;

    public static File a(String str) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        if (AppleMusicApplication.a.a().getExternalFilesDir(null) == null) {
            return null;
        }
        File file = new File(AppleMusicApplication.a.a().getExternalFilesDir(null).getAbsolutePath() + "/" + str);
        if (!file.isDirectory()) {
            file.mkdirs();
        }
        return file;
    }

    public static a b(String str) throws IOException, ClassNotFoundException {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        FileInputStream fileInputStreamOpenFileInput = AppleMusicApplication.a.a().openFileInput("asset_data_" + str);
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStreamOpenFileInput);
        try {
            return (a) objectInputStream.readObject();
        } finally {
            fileInputStreamOpenFileInput.close();
            objectInputStream.close();
        }
    }

    public static boolean c(File file, File file2) throws IOException {
        FileChannel channel = new FileInputStream(file).getChannel();
        FileChannel channel2 = new FileOutputStream(file2).getChannel();
        long j10 = 0;
        while (true) {
            try {
                long jTransferTo = channel.transferTo(j10, 8192L, channel2);
                if (jTransferTo <= 0) {
                    break;
                }
                j10 += jTransferTo;
            } catch (Throwable th2) {
                channel.close();
                channel2.close();
                throw th2;
            }
        }
        channel.close();
        channel2.close();
        if (file2.length() <= 0) {
            return false;
        }
        file.delete();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    public static void d(Context context, File file, String str) {
        a aVarB;
        Exception e10;
        File fileA;
        File file2 = null;
        try {
            aVarB = b(str);
            if (aVarB != null) {
                try {
                    aVarB.f76160a = context;
                    Song song = new Song();
                    song.setId(null);
                    song.setPlaybackEndPointType(3);
                    com.apple.android.music.download.controller.a aVar = com.apple.android.music.download.controller.a.f43025a;
                    fileA = com.apple.android.music.download.a.a(aVarB.f76160a, song);
                    try {
                        if (c(file, fileA)) {
                            try {
                                new SubscriptionAssetFileProcessor(fileA).processAsset(null, null);
                                fileA.getAbsolutePath();
                                fileA.length();
                                throw null;
                            } catch (Exception e11) {
                                c.c(e11);
                            }
                        }
                    } catch (Exception e12) {
                        e10 = e12;
                        c.c(e10);
                        file2 = fileA;
                        file.delete();
                        if (file2 != null) {
                            file2.delete();
                        }
                        if (aVarB != null) {
                            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                            AppleMusicApplication.a.a().deleteFile("asset_data_null");
                            new BaseContentItem(0);
                        }
                    }
                } catch (Exception e13) {
                    e10 = e13;
                    fileA = null;
                }
                file2 = fileA;
            }
        } catch (Exception e14) {
            aVarB = null;
            e10 = e14;
            fileA = null;
        }
        file.delete();
        if (file2 != null) {
            file2.delete();
        }
        if (aVarB != null) {
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.a().deleteFile("asset_data_null");
            new BaseContentItem(0);
        }
    }
}
