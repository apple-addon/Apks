package p726k3;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: k3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.state.GlanceState", m24904f = "GlanceStateDefinition.kt", m24905l = {C13449BR.hideTitle, 140}, m24906m = "getDataStore", m24907v = 1)
public final class C19667c<T> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f63450a;

    /* JADX INFO: renamed from: b */
    public Object f63451b;

    /* JADX INFO: renamed from: c */
    public String f63452c;

    /* JADX INFO: renamed from: d */
    public C8348c f63453d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f63454e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C19670f f63455f;

    /* JADX INFO: renamed from: g */
    public int f63456g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19667c(C19670f c19670f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f63455f = c19670f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f63454e = obj;
        this.f63456g |= Integer.MIN_VALUE;
        C19670f c19670f = C19670f.f63464a;
        return this.f63455f.m26250c(null, null, null, this);
    }
}
