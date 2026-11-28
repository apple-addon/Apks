package p481xg;

import Ig.c;
import Ig.d;
import Ig.e;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements d<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f83847a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f83848b = c.a("rolloutId");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f83849c = c.a("parameterKey");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f83850d = c.a("parameterValue");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f83851e = c.a("variantId");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f83852f = c.a("templateVersion");

    @Override // Ig.a
    public final void encode(Object obj, e eVar) throws IOException {
        l lVar = (l) obj;
        e eVar2 = eVar;
        eVar2.d(f83848b, lVar.d());
        eVar2.d(f83849c, lVar.b());
        eVar2.d(f83850d, lVar.c());
        eVar2.d(f83851e, lVar.f());
        eVar2.b(f83852f, lVar.e());
    }
}
