package p756m0;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p252M.AbstractC3563a;

/* JADX INFO: renamed from: m0.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", m24904f = "TextFieldSelectionState.kt", m24905l = {1544, 1546, 1546}, m24906m = "paste", m24907v = 1)
public final class C20456y extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AbstractC3563a f66462a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f66463b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20448q f66464c;

    /* JADX INFO: renamed from: d */
    public int f66465d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20456y(C20448q c20448q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f66464c = c20448q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f66463b = obj;
        this.f66465d |= Integer.MIN_VALUE;
        return this.f66464c.m26977s(this);
    }
}
