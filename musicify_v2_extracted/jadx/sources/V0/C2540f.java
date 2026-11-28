package V0;

import android.content.Context;
import kotlin.Unit;

/* JADX INFO: renamed from: V0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2540f implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f23249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23250b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p004a1.a f23252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ComponentCallbacks2C2538d f23253e;

    public C2540f(androidx.compose.ui.platform.a aVar) {
        this.f23249a = aVar;
        ComponentCallbacks2C2538d componentCallbacks2C2538d = new ComponentCallbacks2C2538d(this);
        this.f23253e = componentCallbacks2C2538d;
        if (aVar.isAttachedToWindow()) {
            Context context = aVar.getContext();
            if (!this.f23251c) {
                context.getApplicationContext().registerComponentCallbacks(componentCallbacks2C2538d);
                this.f23251c = true;
            }
        }
        aVar.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC2539e(this));
    }

    @Override // V0.I
    public final void a(Y0.e eVar) {
        synchronized (this.f23250b) {
            if (!eVar.f26559s) {
                eVar.f26559s = true;
                eVar.b();
            }
            Unit unit = Unit.f62964a;
        }
    }

    @Override // V0.I
    public final p004a1.k b() {
        p004a1.a aVar = this.f23252d;
        if (aVar != null) {
            return aVar;
        }
        p004a1.a aVar2 = new p004a1.a();
        this.f23252d = aVar2;
        return aVar2;
    }

    @Override // V0.I
    public final Y0.e c() {
        Y0.e eVar;
        synchronized (this.f23250b) {
            this.f23249a.getUniqueDrawingId();
            eVar = new Y0.e(new Y0.h());
        }
        return eVar;
    }
}
