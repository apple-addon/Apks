package com.apple.android.music.download;

import android.util.Pair;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.util.HlsDownloadInfo;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.offline.DownloadRequest;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p067D1.C0748c;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p712ja.C19383J;

/* JADX INFO: renamed from: com.apple.android.music.download.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12349b {
    /* JADX INFO: renamed from: a */
    public static JSONObject m16288a(long j10, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("filename", str);
            jSONObject.put("file_size", Long.toString(j10));
            jSONObject.put("item_playback_id", str2);
            return jSONObject;
        } catch (JSONException e10) {
            e10.toString();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m16289b(File[] fileArr, JSONArray jSONArray) {
        JSONObject jSONObjectM16288a;
        Long lValueOf;
        File[] fileArrListFiles;
        long length;
        if (fileArr == null) {
            return;
        }
        C19971b c19971bM1378s = C0748c.m1378s(fileArr);
        while (c19971bM1378s.hasNext()) {
            File file = (File) c19971bM1378s.next();
            if (file.isDirectory()) {
                String name = file.getName();
                jSONObjectM16288a = null;
                if (C1732w.m2980y(name, DownloadRequest.TYPE_HLS, true)) {
                    m16289b(file.listFiles(), jSONArray);
                } else {
                    C19981l.m26522d(name);
                    try {
                        lValueOf = Long.valueOf(Long.parseLong(name));
                    } catch (Exception unused) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        file.getAbsolutePath();
                        if (file.isDirectory()) {
                            if (HlsDownloadInfo.INSTANCE.deserializing(file).isValid()) {
                                if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                                    length = 0;
                                    for (File file2 : fileArrListFiles) {
                                        length += file2.length();
                                    }
                                } else {
                                    length = 0;
                                }
                                if (length != 0) {
                                    file.getName();
                                    file.getName();
                                    String absolutePath = file.getAbsolutePath();
                                    C19981l.m26524f(absolutePath, "getAbsolutePath(...)");
                                    long j10 = length / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                    String name2 = file.getName();
                                    C19981l.m26524f(name2, "getName(...)");
                                    jSONObjectM16288a = m16288a(j10, absolutePath, name2);
                                }
                            } else {
                                file.getAbsolutePath();
                            }
                        }
                    }
                }
            } else {
                String name3 = file.getName();
                C19981l.m26522d(name3);
                int iM2857N = C1708A.m2857N(name3, '_', 0, 6);
                if (iM2857N == -1) {
                    iM2857N = C1708A.m2857N(name3, '.', 0, 6);
                }
                String strSubstring = name3.substring(0, iM2857N);
                C19981l.m26524f(strSubstring, "substring(...)");
                file.getName();
                file.length();
                String absolutePath2 = file.getAbsolutePath();
                C19981l.m26524f(absolutePath2, "getAbsolutePath(...)");
                jSONObjectM16288a = m16288a(file.length() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), absolutePath2, strSubstring);
            }
            if (jSONObjectM16288a != null) {
                jSONArray.put(jSONObjectM16288a);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m16290c(File file) {
        try {
            if (file.exists()) {
                file.delete();
            }
        } catch (SecurityException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public final File m16291d() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return C12348a.m16286b(AppleMusicApplication.C10541a.m15193a());
    }

    /* JADX INFO: renamed from: e */
    public final Pair<String, Integer> m16292e(boolean z10) {
        File fileM16291d;
        String str;
        int length;
        String strM25689e = C19383J.m25689e();
        if (!z10 || strM25689e == null) {
            fileM16291d = m16291d();
        } else {
            fileM16291d = new File(strM25689e);
            if (!fileM16291d.isDirectory()) {
                fileM16291d = m16291d();
            }
        }
        if (fileM16291d == null || !fileM16291d.isDirectory()) {
            Objects.toString(fileM16291d);
            str = "";
            length = 0;
        } else {
            JSONArray jSONArray = new JSONArray();
            m16289b(fileM16291d.listFiles(), jSONArray);
            length = jSONArray.length();
            jSONArray.length();
            str = fileM16291d + File.separator + "downloaded_assets_metadata.json";
            File file = new File(str);
            JSONObject jSONObject = new JSONObject();
            BufferedWriter bufferedWriter = null;
            try {
                jSONObject.put("download_location", fileM16291d.getAbsolutePath());
                jSONObject.put(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS, jSONArray);
                m16290c(file);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(str));
                try {
                    try {
                        bufferedWriter2.write(jSONObject.toString());
                        bufferedWriter2.flush();
                        try {
                            bufferedWriter2.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    } catch (JSONException e11) {
                        e = e11;
                        bufferedWriter = bufferedWriter2;
                        e.toString();
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        m16290c(file);
                    }
                } catch (IOException e13) {
                    e = e13;
                    bufferedWriter = bufferedWriter2;
                    e.toString();
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    m16290c(file);
                }
            } catch (IOException e15) {
                e = e15;
            } catch (JSONException e16) {
                e = e16;
            }
        }
        return new Pair<>(str, Integer.valueOf(length));
    }
}
