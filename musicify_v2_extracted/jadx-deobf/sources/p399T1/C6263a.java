package p399T1;

import android.os.Bundle;
import java.util.ArrayList;
import p047C3.C0519d0;
import p047C3.C0526h;
import p413Tf.InterfaceC6463e;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p987z3.C25700A;
import p987z3.C25733l;
import p987z3.C25737p;
import p987z3.C25739r;
import p987z3.C25743v;

/* JADX INFO: renamed from: T1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6263a implements InterfaceC6463e {
    /* JADX INFO: renamed from: a */
    public static void m8587a(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        C6809l0 c6809l0M9128g;
        Bundle bundle = (Bundle) obj;
        C25739r c25739r = C25739r.f88781X;
        C25739r.a aVar = new C25739r.a();
        if (bundle != null) {
            ClassLoader classLoader = C0526h.class.getClassLoader();
            int i10 = C0519d0.f1713a;
            bundle.setClassLoader(classLoader);
        }
        String string = bundle.getString(C25739r.f88782Y);
        C25739r c25739r2 = C25739r.f88781X;
        String str = c25739r2.f88833a;
        if (string == null) {
            string = str;
        }
        aVar.f88880a = string;
        String string2 = bundle.getString(C25739r.f88783Z);
        if (string2 == null) {
            string2 = c25739r2.f88834b;
        }
        aVar.f88881b = string2;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(C25739r.f88769D0);
        int i11 = 0;
        if (parcelableArrayList == null) {
            c6809l0M9128g = C6809l0.f23112e;
        } else {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar2 = new AbstractC6765E.a();
            for (int i12 = 0; i12 < parcelableArrayList.size(); i12++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i12);
                bundle2.getClass();
                String string3 = bundle2.getString(C25743v.f88914c);
                String string4 = bundle2.getString(C25743v.f88915d);
                string4.getClass();
                aVar2.m9111c(new C25743v(string3, string4));
            }
            c6809l0M9128g = aVar2.m9128g();
        }
        aVar.f88882c = AbstractC6765E.m9125y(c6809l0M9128g);
        String string5 = bundle.getString(C25739r.f88784a0);
        if (string5 == null) {
            string5 = c25739r2.f88836d;
        }
        aVar.f88883d = string5;
        aVar.f88884e = bundle.getInt(C25739r.f88785b0, c25739r2.f88837e);
        aVar.f88885f = bundle.getInt(C25739r.f88786c0, c25739r2.f88838f);
        aVar.f88886g = bundle.getInt(C25739r.f88770E0, c25739r2.f88839g);
        aVar.f88887h = bundle.getInt(C25739r.f88787d0, c25739r2.f88840h);
        aVar.f88888i = bundle.getInt(C25739r.f88788e0, c25739r2.f88841i);
        String string6 = bundle.getString(C25739r.f88789f0);
        if (string6 == null) {
            string6 = c25739r2.f88843k;
        }
        aVar.f88889j = string6;
        String string7 = bundle.getString(C25739r.f88774I0);
        if (string7 == null) {
            string7 = c25739r2.f88845m;
        }
        aVar.f88891l = string7;
        String string8 = bundle.getString(C25739r.f88790g0);
        if (string8 == null) {
            string8 = c25739r2.f88846n;
        }
        aVar.f88892m = C25700A.m32069n(string8);
        String string9 = bundle.getString(C25739r.f88791h0);
        if (string9 == null) {
            string9 = c25739r2.f88847o;
        }
        aVar.f88893n = C25700A.m32069n(string9);
        aVar.f88894o = bundle.getInt(C25739r.f88792i0, c25739r2.f88848p);
        ArrayList arrayList = new ArrayList();
        while (true) {
            byte[] byteArray = bundle.getByteArray(C25739r.f88793j0 + "_" + Integer.toString(i11, 36));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i11++;
        }
        aVar.f88896q = arrayList;
        aVar.f88897r = (C25737p) bundle.getParcelable(C25739r.f88794k0);
        aVar.f88898s = bundle.getLong(C25739r.f88795l0, c25739r2.f88852t);
        aVar.f88900u = bundle.getInt(C25739r.f88796m0, c25739r2.f88854v);
        aVar.f88901v = bundle.getInt(C25739r.f88797n0, c25739r2.f88855w);
        aVar.f88902w = bundle.getInt(C25739r.f88772G0, c25739r2.f88856x);
        aVar.f88903x = bundle.getInt(C25739r.f88773H0, c25739r2.f88857y);
        aVar.f88904y = bundle.getFloat(C25739r.f88798o0, c25739r2.f88858z);
        aVar.f88905z = bundle.getInt(C25739r.f88799p0, c25739r2.f88810A);
        aVar.f88859A = bundle.getFloat(C25739r.f88800q0, c25739r2.f88811B);
        aVar.f88860B = bundle.getByteArray(C25739r.f88801r0);
        aVar.f88861C = bundle.getInt(C25739r.f88802s0, c25739r2.f88813D);
        aVar.f88863E = bundle.getInt(C25739r.f88771F0, c25739r2.f88815F);
        Bundle bundle3 = bundle.getBundle(C25739r.f88803t0);
        if (bundle3 != null) {
            aVar.f88862D = new C25733l(bundle3.getInt(C25733l.f88701i, -1), bundle3.getInt(C25733l.f88702j, -1), bundle3.getInt(C25733l.f88703k, -1), bundle3.getInt(C25733l.f88705m, -1), bundle3.getInt(C25733l.f88706n, -1), bundle3.getByteArray(C25733l.f88704l));
        }
        aVar.f88864F = bundle.getInt(C25739r.f88804u0, c25739r2.f88816G);
        aVar.f88865G = bundle.getInt(C25739r.f88805v0, c25739r2.f88817H);
        aVar.f88866H = bundle.getInt(C25739r.f88806w0, c25739r2.f88818I);
        aVar.f88867I = bundle.getInt(C25739r.f88807x0, c25739r2.f88819J);
        aVar.f88868J = bundle.getInt(C25739r.f88808y0, c25739r2.f88820K);
        aVar.f88869K = bundle.getInt(C25739r.f88809z0, c25739r2.f88821L);
        aVar.f88871M = bundle.getInt(C25739r.f88767B0, c25739r2.f88823N);
        aVar.f88872N = bundle.getInt(C25739r.f88768C0, c25739r2.f88824O);
        aVar.f88873O = bundle.getInt(C25739r.f88766A0, c25739r2.f88825P);
        aVar.f88876R = bundle.getString(C25739r.f88775J0);
        aVar.f88875Q = bundle.getString(C25739r.f88776K0);
        aVar.f88874P = bundle.getString(C25739r.f88777L0);
        aVar.f88877S = bundle.getInt(C25739r.f88778M0);
        aVar.f88878T = bundle.getString(C25739r.f88779N0);
        aVar.f88879U = bundle.getBoolean(C25739r.f88780O0);
        return new C25739r(aVar);
    }
}
