package p497Y;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p419U0.C6544d;

/* JADX INFO: renamed from: Y.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", m24904f = "BringIntoViewRequester.kt", m24905l = {102}, m24906m = "bringIntoView", m24907v = 1)
public final class C7869c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C6544d f26855a;

    /* JADX INFO: renamed from: b */
    public Object[] f26856b;

    /* JADX INFO: renamed from: c */
    public int f26857c;

    /* JADX INFO: renamed from: d */
    public int f26858d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f26859e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7870d f26860f;

    /* JADX INFO: renamed from: g */
    public int f26861g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7869c(C7870d c7870d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f26860f = c7870d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f26859e = obj;
        this.f26861g |= Integer.MIN_VALUE;
        return this.f26860f.mo10315a(null, this);
    }
}
