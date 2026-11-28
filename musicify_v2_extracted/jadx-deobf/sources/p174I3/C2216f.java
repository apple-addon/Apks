package p174I3;

import android.text.TextUtils;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.stream.Collectors;
import p112F3.C1255m;
import p134G4.C1505A;
import p195J3.C2446B;
import p195J3.C2448C;
import p987z3.C25733l;
import p987z3.C25739r;

/* JADX INFO: renamed from: I3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2216f {

    /* JADX INFO: renamed from: a */
    public final String f7126a;

    /* JADX INFO: renamed from: b */
    public final C25739r f7127b;

    /* JADX INFO: renamed from: c */
    public final C25739r f7128c;

    /* JADX INFO: renamed from: d */
    public final int f7129d;

    /* JADX INFO: renamed from: e */
    public final int f7130e;

    public C2216f(String str, C25739r c25739r, C25739r c25739r2, int i10, int i11) {
        C1255m.m2200n(i10 == 0 || i11 == 0);
        C1255m.m2200n(true ^ TextUtils.isEmpty(str));
        this.f7126a = str;
        c25739r.getClass();
        this.f7127b = c25739r;
        c25739r2.getClass();
        this.f7128c = c25739r2;
        this.f7129d = i10;
        this.f7130e = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2216f.class == obj.getClass()) {
            C2216f c2216f = (C2216f) obj;
            if (this.f7129d == c2216f.f7129d && this.f7130e == c2216f.f7130e && this.f7126a.equals(c2216f.f7126a) && this.f7127b.equals(c2216f.f7127b) && this.f7128c.equals(c2216f.f7128c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7128c.hashCode() + ((this.f7127b.hashCode() + C2448C.m3853a((((527 + this.f7129d) * 31) + this.f7130e) * 31, 31, this.f7126a)) * 31);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        int i10 = this.f7130e;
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
        C25739r c25739r = this.f7128c;
        C25739r c25739r2 = this.f7127b;
        if (i11 != 0) {
            arrayList.add("MimeType " + c25739r2.f88847o + " -> " + c25739r.f88847o);
        }
        if ((i10 & 16) != 0) {
            arrayList.add("Operating rate " + String.valueOf(c25739r2.f88858z) + " -> " + String.valueOf(c25739r.f88858z));
        }
        if ((i10 & 32) != 0) {
            arrayList.add("Initialization data");
        }
        if ((i10 & 128) != 0) {
            arrayList.add("DRM session");
        }
        if ((i10 & 64) != 0) {
            arrayList.add("Max input size exceeded " + String.valueOf(c25739r2.f88848p) + " -> " + String.valueOf(c25739r.f88848p));
        }
        if ((i10 & 256) != 0) {
            arrayList.add("Max resolution exceeded " + (c25739r2.f88854v + "x" + c25739r2.f88855w) + " -> " + (c25739r.f88854v + "x" + c25739r.f88855w));
        }
        if ((i10 & 512) != 0) {
            arrayList.add("Resolution " + (c25739r2.f88854v + "x" + c25739r2.f88855w) + " -> " + (c25739r.f88854v + "x" + c25739r.f88855w));
        }
        if ((i10 & 1024) != 0) {
            arrayList.add("Rotation " + String.valueOf(c25739r2.f88810A) + " -> " + String.valueOf(c25739r.f88810A));
        }
        String str = "";
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            C25733l c25733l = c25739r2.f88814E;
            String string = c25733l != null ? c25733l.toString() : "";
            C25733l c25733l2 = c25739r.f88814E;
            arrayList.add("Color info " + string + " -> " + (c25733l2 != null ? c25733l2.toString() : ""));
        }
        if ((i10 & 4096) != 0) {
            arrayList.add("Channel count" + String.valueOf(c25739r2.f88816G) + " -> " + String.valueOf(c25739r.f88816G));
        }
        if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
            arrayList.add("Sample rate" + String.valueOf(c25739r2.f88817H) + " -> " + String.valueOf(c25739r.f88817H));
        }
        if ((i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            arrayList.add("Audio encoding");
        }
        if ((i10 & 32768) != 0) {
            arrayList.add("Audio bypass possible");
        }
        int i12 = this.f7129d;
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
        C1505A.m2596c(sb2, this.f7126a, "' result=", str, ", reasons=[");
        return C2446B.m3847a(sb2, (String) arrayList.stream().collect(Collectors.joining()), "])");
    }
}
