package Mf;

import Rf.B;
import Rf.C2018d;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f12511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ve.l f12513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Kf.f f12514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2018d f12515e;

    public p(Context context, B b10, Kf.f fVar) {
        Ve.l lVar = new Ve.l();
        this.f12513c = lVar;
        this.f12512b = context.getPackageName();
        this.f12511a = b10;
        this.f12514d = fVar;
        C2018d c2018d = new C2018d(context, b10, q.f12516a, new E5.c(2));
        this.f12515e = c2018d;
        c2018d.a().post(new i(this, lVar, context));
    }

    public static Bundle a(p pVar, v vVar, long j10, long j11) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", pVar.f12512b);
        bundle.putLong("cloud.prj", j10);
        bundle.putString("nonce", null);
        bundle.putLong("warm.up.sid", j11);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 5);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        bundle.putIntegerArrayList("request.verdict.opt.out", new ArrayList<>(vVar.f12523a));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Rf.u(5, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(F3.m.i(arrayList)));
        return bundle;
    }

    public static Bundle b(p pVar, long j10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", pVar.f12512b);
        bundle.putLong("cloud.prj", j10);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 5);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Rf.u(4, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(F3.m.i(arrayList)));
        return bundle;
    }

    public static boolean c(p pVar) {
        Ve.l lVar = pVar.f12513c;
        return lVar.f24187a.o() && ((Integer) lVar.f24187a.k()).intValue() == 0;
    }
}
