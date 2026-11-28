package p726k3;

import android.content.Context;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;

/* JADX INFO: renamed from: k3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.state.GlanceState", m24904f = "GlanceStateDefinition.kt", m24905l = {C13449BR.hideTitle}, m24906m = "deleteStore", m24907v = 1)
public final class C19666b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Context f63443a;

    /* JADX INFO: renamed from: b */
    public InterfaceC19671g f63444b;

    /* JADX INFO: renamed from: c */
    public String f63445c;

    /* JADX INFO: renamed from: d */
    public C8348c f63446d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f63447e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C19670f f63448f;

    /* JADX INFO: renamed from: g */
    public int f63449g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19666b(C19670f c19670f, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f63448f = c19670f;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f63447e = obj;
        this.f63449g |= Integer.MIN_VALUE;
        return this.f63448f.m26249b(null, null, null, this);
    }
}
