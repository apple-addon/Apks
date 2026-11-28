package p255m4;

import C3.C0993k;
import C3.C1005x;
import F3.m;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p509z3.y;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f65092f;

    public b(int i10, String str, String str2, String str3, boolean z10, int i11) {
        m.n(i11 == -1 || i11 > 0);
        this.f65087a = i10;
        this.f65088b = str;
        this.f65089c = str2;
        this.f65090d = str3;
        this.f65091e = z10;
        this.f65092f = i11;
    }

    public static b b(Map<String, List<String>> map) {
        boolean z10;
        int i10;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i11;
        List<String> list = map.get("icy-br");
        boolean z11 = true;
        int i12 = -1;
        if (list != null) {
            String str4 = list.get(0);
            try {
                i11 = Integer.parseInt(str4) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                if (i11 > 0) {
                    z10 = true;
                } else {
                    try {
                        C1005x.g("Invalid bitrate: " + str4);
                        z10 = false;
                        i11 = -1;
                    } catch (NumberFormatException unused) {
                        C0993k.g("Invalid bitrate header: ", str4);
                        z10 = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i11 = -1;
            }
            i10 = i11;
        } else {
            z10 = false;
            i10 = -1;
        }
        List<String> list2 = map.get("icy-genre");
        if (list2 != null) {
            str = list2.get(0);
            z10 = true;
        } else {
            str = null;
        }
        List<String> list3 = map.get("icy-name");
        if (list3 != null) {
            str2 = list3.get(0);
            z10 = true;
        } else {
            str2 = null;
        }
        List<String> list4 = map.get("icy-url");
        if (list4 != null) {
            str3 = list4.get(0);
            z10 = true;
        } else {
            str3 = null;
        }
        List<String> list5 = map.get("icy-pub");
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z10 = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get("icy-metaint");
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                int i13 = Integer.parseInt(str5);
                if (i13 > 0) {
                    i12 = i13;
                } else {
                    try {
                        C1005x.g("Invalid metadata interval: " + str5);
                        z11 = z10;
                    } catch (NumberFormatException unused3) {
                        i12 = i13;
                        C0993k.g("Invalid metadata interval: ", str5);
                    }
                }
                z10 = z11;
            } catch (NumberFormatException unused4) {
            }
        }
        int i14 = i12;
        if (z10) {
            return new b(i10, str, str2, str3, zEquals, i14);
        }
        return null;
    }

    @Override // z3.z.a
    public final void a(y.a aVar) {
        String str = this.f65089c;
        if (str != null) {
            aVar.f87199G = str;
        }
        String str2 = this.f65088b;
        if (str2 != null) {
            aVar.f87197E = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f65087a == bVar.f65087a && Objects.equals(this.f65088b, bVar.f65088b) && Objects.equals(this.f65089c, bVar.f65089c) && Objects.equals(this.f65090d, bVar.f65090d) && this.f65091e == bVar.f65091e && this.f65092f == bVar.f65092f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (527 + this.f65087a) * 31;
        String str = this.f65088b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f65089c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f65090d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f65091e ? 1 : 0)) * 31) + this.f65092f;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.f65089c + "\", genre=\"" + this.f65088b + "\", bitrate=" + this.f65087a + ", metadataInterval=" + this.f65092f;
    }
}
