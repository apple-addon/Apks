package p268Mf;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import p093E5.C1001c;
import p112F3.C1255m;
import p228Kf.C3300f;
import p372Rf.C5396B;
import p372Rf.C5405d;
import p372Rf.C5422u;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Mf.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3736p {

    /* JADX INFO: renamed from: a */
    public final C5396B f12664a;

    /* JADX INFO: renamed from: b */
    public final String f12665b;

    /* JADX INFO: renamed from: c */
    public final C7202l f12666c;

    /* JADX INFO: renamed from: d */
    public final C3300f f12667d;

    /* JADX INFO: renamed from: e */
    public final C5405d f12668e;

    public C3736p(Context context, C5396B c5396b, C3300f c3300f) {
        C7202l c7202l = new C7202l();
        this.f12666c = c7202l;
        this.f12665b = context.getPackageName();
        this.f12664a = c5396b;
        this.f12667d = c3300f;
        C5405d c5405d = new C5405d(context, c5396b, C3737q.f12669a, new C1001c(2));
        this.f12668e = c5405d;
        c5405d.m8029a().post(new C3729i(this, c7202l, context));
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m5751a(C3736p c3736p, C3742v c3742v, long j10, long j11) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", c3736p.f12665b);
        bundle.putLong("cloud.prj", j10);
        bundle.putString("nonce", null);
        bundle.putLong("warm.up.sid", j11);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 5);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        bundle.putIntegerArrayList("request.verdict.opt.out", new ArrayList<>(c3742v.f12676a));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C5422u(5, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(C1255m.m2195i(arrayList)));
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m5752b(C3736p c3736p, long j10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", c3736p.f12665b);
        bundle.putLong("cloud.prj", j10);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 5);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C5422u(4, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(C1255m.m2195i(arrayList)));
        return bundle;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5753c(C3736p c3736p) {
        C7202l c7202l = c3736p.f12666c;
        return c7202l.f24506a.mo9675o() && ((Integer) c7202l.f24506a.mo9671k()).intValue() == 0;
    }
}
