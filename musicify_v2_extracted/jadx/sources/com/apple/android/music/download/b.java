package com.apple.android.music.download;

import Gj.A;
import Gj.w;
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
import kotlin.jvm.internal.C5258b;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p202ja.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static JSONObject a(long j10, String str, String str2) {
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

    public static void b(File[] fileArr, JSONArray jSONArray) {
        JSONObject jSONObjectA;
        Long lValueOf;
        File[] fileArrListFiles;
        long length;
        if (fileArr == null) {
            return;
        }
        C5258b c5258bS = D1.c.s(fileArr);
        while (c5258bS.hasNext()) {
            File file = (File) c5258bS.next();
            if (file.isDirectory()) {
                String name = file.getName();
                jSONObjectA = null;
                if (w.y(name, DownloadRequest.TYPE_HLS, true)) {
                    b(file.listFiles(), jSONArray);
                } else {
                    l.d(name);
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
                                    l.f(absolutePath, "getAbsolutePath(...)");
                                    long j10 = length / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                    String name2 = file.getName();
                                    l.f(name2, "getName(...)");
                                    jSONObjectA = a(j10, absolutePath, name2);
                                }
                            } else {
                                file.getAbsolutePath();
                            }
                        }
                    }
                }
            } else {
                String name3 = file.getName();
                l.d(name3);
                int iN = A.N(name3, '_', 0, 6);
                if (iN == -1) {
                    iN = A.N(name3, '.', 0, 6);
                }
                String strSubstring = name3.substring(0, iN);
                l.f(strSubstring, "substring(...)");
                file.getName();
                file.length();
                String absolutePath2 = file.getAbsolutePath();
                l.f(absolutePath2, "getAbsolutePath(...)");
                jSONObjectA = a(file.length() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE), absolutePath2, strSubstring);
            }
            if (jSONObjectA != null) {
                jSONArray.put(jSONObjectA);
            }
        }
    }

    public static void c(File file) {
        try {
            if (file.exists()) {
                file.delete();
            }
        } catch (SecurityException e10) {
            e10.printStackTrace();
        }
    }

    public final File d() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return a.b(AppleMusicApplication.a.a());
    }

    public final Pair<String, Integer> e(boolean z10) {
        File fileD;
        String str;
        int length;
        String strE = J.e();
        if (!z10 || strE == null) {
            fileD = d();
        } else {
            fileD = new File(strE);
            if (!fileD.isDirectory()) {
                fileD = d();
            }
        }
        if (fileD == null || !fileD.isDirectory()) {
            Objects.toString(fileD);
            str = "";
            length = 0;
        } else {
            JSONArray jSONArray = new JSONArray();
            b(fileD.listFiles(), jSONArray);
            length = jSONArray.length();
            jSONArray.length();
            str = fileD + File.separator + "downloaded_assets_metadata.json";
            File file = new File(str);
            JSONObject jSONObject = new JSONObject();
            BufferedWriter bufferedWriter = null;
            try {
                jSONObject.put("download_location", fileD.getAbsolutePath());
                jSONObject.put(GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS, jSONArray);
                c(file);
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
                        c(file);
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
                    c(file);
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
