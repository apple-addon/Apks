package p705j3;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.concurrent.atomic.AtomicBoolean;
import p253M0.InterfaceC3572e;
import p334Pj.InterfaceC4684j;
import p334Pj.InterfaceC4696v;

/* JADX INFO: renamed from: j3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.GlobalSnapshotManagerKt", m24904f = "GlobalSnapshotManager.kt", m24905l = {87}, m24906m = "globalSnapshotMonitor", m24907v = 1)
public final class C19275b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AtomicBoolean f61612a;

    /* JADX INFO: renamed from: b */
    public InterfaceC3572e f61613b;

    /* JADX INFO: renamed from: c */
    public InterfaceC4696v f61614c;

    /* JADX INFO: renamed from: d */
    public InterfaceC4684j f61615d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f61616e;

    /* JADX INFO: renamed from: f */
    public int f61617f;

    public C19275b() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61616e = obj;
        this.f61617f |= Integer.MIN_VALUE;
        return C19276c.m25625a(this);
    }
}
