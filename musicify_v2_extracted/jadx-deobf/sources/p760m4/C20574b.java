package p760m4;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p047C3.C0532k;
import p047C3.C0550x;
import p112F3.C1255m;
import p987z3.C25746y;
import p987z3.C25747z;

/* JADX INFO: renamed from: m4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20574b implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final int f66738a;

    /* JADX INFO: renamed from: b */
    public final String f66739b;

    /* JADX INFO: renamed from: c */
    public final String f66740c;

    /* JADX INFO: renamed from: d */
    public final String f66741d;

    /* JADX INFO: renamed from: e */
    public final boolean f66742e;

    /* JADX INFO: renamed from: f */
    public final int f66743f;

    public C20574b(int i10, String str, String str2, String str3, boolean z10, int i11) {
        C1255m.m2200n(i11 == -1 || i11 > 0);
        this.f66738a = i10;
        this.f66739b = str;
        this.f66740c = str2;
        this.f66741d = str3;
        this.f66742e = z10;
        this.f66743f = i11;
    }

    /* JADX INFO: renamed from: b */
    public static C20574b m27122b(Map<String, List<String>> map) {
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
                        C0550x.m1062g("Invalid bitrate: " + str4);
                        z10 = false;
                        i11 = -1;
                    } catch (NumberFormatException unused) {
                        C0532k.m1029g("Invalid bitrate header: ", str4);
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
                        C0550x.m1062g("Invalid metadata interval: " + str5);
                        z11 = z10;
                    } catch (NumberFormatException unused3) {
                        i12 = i13;
                        C0532k.m1029g("Invalid metadata interval: ", str5);
                    }
                }
                z10 = z11;
            } catch (NumberFormatException unused4) {
            }
        }
        int i14 = i12;
        if (z10) {
            return new C20574b(i10, str, str2, str3, zEquals, i14);
        }
        return null;
    }

    @Override // p987z3.C25747z.a
    /* JADX INFO: renamed from: a */
    public final void mo26666a(C25746y.a aVar) {
        String str = this.f66740c;
        if (str != null) {
            aVar.f89142G = str;
        }
        String str2 = this.f66739b;
        if (str2 != null) {
            aVar.f89140E = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20574b.class == obj.getClass()) {
            C20574b c20574b = (C20574b) obj;
            if (this.f66738a == c20574b.f66738a && Objects.equals(this.f66739b, c20574b.f66739b) && Objects.equals(this.f66740c, c20574b.f66740c) && Objects.equals(this.f66741d, c20574b.f66741d) && this.f66742e == c20574b.f66742e && this.f66743f == c20574b.f66743f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = (527 + this.f66738a) * 31;
        String str = this.f66739b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f66740c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f66741d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f66742e ? 1 : 0)) * 31) + this.f66743f;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.f66740c + "\", genre=\"" + this.f66739b + "\", bitrate=" + this.f66738a + ", metadataInterval=" + this.f66743f;
    }
}
