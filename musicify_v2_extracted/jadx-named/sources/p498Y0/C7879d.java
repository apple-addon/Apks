package p498Y0;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Y0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.graphics.layer.GraphicsLayer", m24904f = "AndroidGraphicsLayer.android.kt", m24905l = {869}, m24906m = "toImageBitmap", m24907v = 1)
public final class C7879d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f26892a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7880e f26893b;

    /* JADX INFO: renamed from: c */
    public int f26894c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7879d(C7880e c7880e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f26893b = c7880e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f26892a = obj;
        this.f26894c |= Integer.MIN_VALUE;
        return this.f26893b.m10331l(this);
    }
}
