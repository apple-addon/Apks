package T1;

import C3.C0990h;
import C3.d0;
import Uf.E;
import Uf.l0;
import android.os.Bundle;
import java.util.ArrayList;
import p509z3.A;
import p509z3.C7049l;
import p509z3.C7053p;
import p509z3.C7058v;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Tf.e {
    public static void a(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        l0 l0VarG;
        Bundle bundle = (Bundle) obj;
        r rVar = r.f86850X;
        r.a aVar = new r.a();
        if (bundle != null) {
            ClassLoader classLoader = C0990h.class.getClassLoader();
            int i10 = d0.f1720a;
            bundle.setClassLoader(classLoader);
        }
        String string = bundle.getString(r.f86851Y);
        r rVar2 = r.f86850X;
        String str = rVar2.f86902a;
        if (string == null) {
            string = str;
        }
        aVar.f86947a = string;
        String string2 = bundle.getString(r.f86852Z);
        if (string2 == null) {
            string2 = rVar2.f86903b;
        }
        aVar.f86948b = string2;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(r.f86838D0);
        int i11 = 0;
        if (parcelableArrayList == null) {
            l0VarG = l0.f22820e;
        } else {
            E.b bVar = E.f22670b;
            E.a aVar2 = new E.a();
            for (int i12 = 0; i12 < parcelableArrayList.size(); i12++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i12);
                bundle2.getClass();
                String string3 = bundle2.getString(C7058v.f86979c);
                String string4 = bundle2.getString(C7058v.f86980d);
                string4.getClass();
                aVar2.c(new C7058v(string3, string4));
            }
            l0VarG = aVar2.g();
        }
        aVar.f86949c = E.y(l0VarG);
        String string5 = bundle.getString(r.f86853a0);
        if (string5 == null) {
            string5 = rVar2.f86905d;
        }
        aVar.f86950d = string5;
        aVar.f86951e = bundle.getInt(r.f86854b0, rVar2.f86906e);
        aVar.f86952f = bundle.getInt(r.f86855c0, rVar2.f86907f);
        aVar.f86953g = bundle.getInt(r.f86839E0, rVar2.f86908g);
        aVar.f86954h = bundle.getInt(r.f86856d0, rVar2.f86909h);
        aVar.f86955i = bundle.getInt(r.f86857e0, rVar2.f86910i);
        String string6 = bundle.getString(r.f86858f0);
        if (string6 == null) {
            string6 = rVar2.f86912k;
        }
        aVar.f86956j = string6;
        String string7 = bundle.getString(r.f86843I0);
        if (string7 == null) {
            string7 = rVar2.f86913m;
        }
        aVar.l = string7;
        String string8 = bundle.getString(r.f86859g0);
        if (string8 == null) {
            string8 = rVar2.f86914n;
        }
        aVar.f86958m = A.n(string8);
        String string9 = bundle.getString(r.f86860h0);
        if (string9 == null) {
            string9 = rVar2.f86915o;
        }
        aVar.f86959n = A.n(string9);
        aVar.f86960o = bundle.getInt(r.f86861i0, rVar2.f86916p);
        ArrayList arrayList = new ArrayList();
        while (true) {
            byte[] byteArray = bundle.getByteArray(r.f86862j0 + "_" + Integer.toString(i11, 36));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i11++;
        }
        aVar.f86962q = arrayList;
        aVar.f86963r = (C7053p) bundle.getParcelable(r.f86863k0);
        aVar.f86964s = bundle.getLong(r.f86864l0, rVar2.f86920t);
        aVar.f86966u = bundle.getInt(r.f86865m0, rVar2.f86922v);
        aVar.f86967v = bundle.getInt(r.f86866n0, rVar2.w);
        aVar.w = bundle.getInt(r.f86841G0, rVar2.f86923x);
        aVar.f86968x = bundle.getInt(r.f86842H0, rVar2.f86924y);
        aVar.f86969y = bundle.getFloat(r.f86867o0, rVar2.f86925z);
        aVar.f86970z = bundle.getInt(r.f86868p0, rVar2.f86879A);
        aVar.f86926A = bundle.getFloat(r.f86869q0, rVar2.f86880B);
        aVar.f86927B = bundle.getByteArray(r.f86870r0);
        aVar.f86928C = bundle.getInt(r.f86871s0, rVar2.f86882D);
        aVar.f86930E = bundle.getInt(r.f86840F0, rVar2.f86884F);
        Bundle bundle3 = bundle.getBundle(r.f86872t0);
        if (bundle3 != null) {
            aVar.f86929D = new C7049l(bundle3.getInt(C7049l.f86772i, -1), bundle3.getInt(C7049l.f86773j, -1), bundle3.getInt(C7049l.f86774k, -1), bundle3.getInt(C7049l.f86775m, -1), bundle3.getInt(C7049l.f86776n, -1), bundle3.getByteArray(C7049l.l));
        }
        aVar.f86931F = bundle.getInt(r.f86873u0, rVar2.f86885G);
        aVar.f86932G = bundle.getInt(r.f86874v0, rVar2.f86886H);
        aVar.f86933H = bundle.getInt(r.f86875w0, rVar2.f86887I);
        aVar.f86934I = bundle.getInt(r.f86876x0, rVar2.f86888J);
        aVar.f86935J = bundle.getInt(r.f86877y0, rVar2.f86889K);
        aVar.f86936K = bundle.getInt(r.f86878z0, rVar2.f86890L);
        aVar.f86938M = bundle.getInt(r.f86836B0, rVar2.f86892N);
        aVar.f86939N = bundle.getInt(r.f86837C0, rVar2.f86893O);
        aVar.f86940O = bundle.getInt(r.f86835A0, rVar2.f86894P);
        aVar.f86943R = bundle.getString(r.f86844J0);
        aVar.f86942Q = bundle.getString(r.f86845K0);
        aVar.f86941P = bundle.getString(r.f86846L0);
        aVar.f86944S = bundle.getInt(r.f86847M0);
        aVar.f86945T = bundle.getString(r.f86848N0);
        aVar.f86946U = bundle.getBoolean(r.f86849O0);
        return new r(aVar);
    }
}
