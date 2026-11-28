package p756m0;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: m0.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", m24904f = "TextFieldSelectionState.kt", m24905l = {537}, m24906m = "startToolbarAndHandlesVisibilityObserver", m24907v = 1)
public final class C20421B extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f66283a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20448q f66284b;

    /* JADX INFO: renamed from: c */
    public int f66285c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20421B(C20448q c20448q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f66284b = c20448q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f66283a = obj;
        this.f66285c |= Integer.MIN_VALUE;
        return this.f66284b.m26982x(this);
    }
}
