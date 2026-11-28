package p756m0;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19963E;

/* JADX INFO: renamed from: m0.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", m24904f = "TextFieldSelectionState.kt", m24905l = {676}, m24906m = "detectCursorHandleDragGestures", m24907v = 1)
public final class C20450s extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19963E f66445a;

    /* JADX INFO: renamed from: b */
    public C19963E f66446b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f66447c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20448q f66448d;

    /* JADX INFO: renamed from: e */
    public int f66449e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20450s(C20448q c20448q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f66448d = c20448q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f66447c = obj;
        this.f66449e |= Integer.MIN_VALUE;
        return C20448q.m26958a(this.f66448d, null, this);
    }
}
