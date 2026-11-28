package p756m0;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: m0.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", m24904f = "TextFieldSelectionState.kt", m24905l = {1577, 1577}, m24906m = "pasteAsPlainText", m24907v = 1)
public final class C20457z extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f66466a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20448q f66467b;

    /* JADX INFO: renamed from: c */
    public int f66468c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20457z(C20448q c20448q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f66467b = c20448q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f66466a = obj;
        this.f66468c |= Integer.MIN_VALUE;
        return this.f66467b.m26978t(this);
    }
}
