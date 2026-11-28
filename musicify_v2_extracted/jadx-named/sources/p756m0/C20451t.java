package p756m0;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19963E;
import p558b0.EnumC9597F0;

/* JADX INFO: renamed from: m0.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState", m24904f = "TextFieldSelectionState.kt", m24905l = {1137}, m24906m = "detectSelectionHandleDragGestures", m24907v = 1)
public final class C20451t extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19963E f66450a;

    /* JADX INFO: renamed from: b */
    public C19963E f66451b;

    /* JADX INFO: renamed from: c */
    public EnumC9597F0 f66452c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f66453d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C20448q f66454e;

    /* JADX INFO: renamed from: f */
    public int f66455f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20451t(C20448q c20448q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f66454e = c20448q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f66453d = obj;
        this.f66455f |= Integer.MIN_VALUE;
        return C20448q.m26959b(this.f66454e, null, false, this);
    }
}
