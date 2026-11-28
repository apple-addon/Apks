package I3;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.stream.Collectors;
import p509z3.C7049l;

/* JADX INFO: renamed from: I3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1285f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p509z3.r f7057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p509z3.r f7058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7060e;

    public C1285f(String str, p509z3.r rVar, p509z3.r rVar2, int i10, int i11) {
        F3.m.n(i10 == 0 || i11 == 0);
        F3.m.n(true ^ TextUtils.isEmpty(str));
        this.f7056a = str;
        rVar.getClass();
        this.f7057b = rVar;
        rVar2.getClass();
        this.f7058c = rVar2;
        this.f7059d = i10;
        this.f7060e = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1285f.class == obj.getClass()) {
            C1285f c1285f = (C1285f) obj;
            if (this.f7059d == c1285f.f7059d && this.f7060e == c1285f.f7060e && this.f7056a.equals(c1285f.f7056a) && this.f7057b.equals(c1285f.f7057b) && this.f7058c.equals(c1285f.f7058c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7058c.hashCode() + ((this.f7057b.hashCode() + J3.C.a((((527 + this.f7059d) * 31) + this.f7060e) * 31, 31, this.f7056a)) * 31);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        int i10 = this.f7060e;
        if ((i10 & 1) != 0) {
            arrayList.add("Reuse not implemented");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("Workaround");
        }
        if ((i10 & 4) != 0) {
            arrayList.add("App override");
        }
        int i11 = i10 & 8;
        p509z3.r rVar = this.f7058c;
        p509z3.r rVar2 = this.f7057b;
        if (i11 != 0) {
            arrayList.add("MimeType " + rVar2.f86915o + " -> " + rVar.f86915o);
        }
        if ((i10 & 16) != 0) {
            arrayList.add("Operating rate " + String.valueOf(rVar2.f86925z) + " -> " + String.valueOf(rVar.f86925z));
        }
        if ((i10 & 32) != 0) {
            arrayList.add("Initialization data");
        }
        if ((i10 & 128) != 0) {
            arrayList.add("DRM session");
        }
        if ((i10 & 64) != 0) {
            arrayList.add("Max input size exceeded " + String.valueOf(rVar2.f86916p) + " -> " + String.valueOf(rVar.f86916p));
        }
        if ((i10 & 256) != 0) {
            arrayList.add("Max resolution exceeded " + (rVar2.f86922v + "x" + rVar2.w) + " -> " + (rVar.f86922v + "x" + rVar.w));
        }
        if ((i10 & 512) != 0) {
            arrayList.add("Resolution " + (rVar2.f86922v + "x" + rVar2.w) + " -> " + (rVar.f86922v + "x" + rVar.w));
        }
        if ((i10 & 1024) != 0) {
            arrayList.add("Rotation " + String.valueOf(rVar2.f86879A) + " -> " + String.valueOf(rVar.f86879A));
        }
        String str = "";
        if ((i10 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            C7049l c7049l = rVar2.f86883E;
            String string = c7049l != null ? c7049l.toString() : "";
            C7049l c7049l2 = rVar.f86883E;
            arrayList.add("Color info " + string + " -> " + (c7049l2 != null ? c7049l2.toString() : ""));
        }
        if ((i10 & 4096) != 0) {
            arrayList.add("Channel count" + String.valueOf(rVar2.f86885G) + " -> " + String.valueOf(rVar.f86885G));
        }
        if ((i10 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0) {
            arrayList.add("Sample rate" + String.valueOf(rVar2.f86886H) + " -> " + String.valueOf(rVar.f86886H));
        }
        if ((i10 & com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            arrayList.add("Audio encoding");
        }
        if ((i10 & 32768) != 0) {
            arrayList.add("Audio bypass possible");
        }
        int i12 = this.f7059d;
        if (i12 == 0) {
            str = "No";
        } else if (i12 == 1) {
            str = "Yes with flush";
        } else if (i12 == 2) {
            str = "Yes with reconfiguration";
        } else if (i12 == 3) {
            str = "Yes without reconfiguration";
        }
        StringBuilder sb2 = new StringBuilder("DecoderReuseEvaluation(decoderName='");
        G4.A.c(sb2, this.f7056a, "' result=", str, ", reasons=[");
        return J3.B.a(sb2, (String) arrayList.stream().collect(Collectors.joining()), "])");
    }
}
