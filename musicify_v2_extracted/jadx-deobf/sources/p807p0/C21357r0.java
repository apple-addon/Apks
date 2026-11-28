package p807p0;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: p0.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager", m24904f = "TextFieldSelectionManager.kt", m24905l = {822}, m24906m = "updateClipboardEntry$foundation", m24907v = 1)
public final class C21357r0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21353p0 f69374a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f69375b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21353p0 f69376c;

    /* JADX INFO: renamed from: d */
    public int f69377d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21357r0(C21353p0 c21353p0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69376c = c21353p0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69375b = obj;
        this.f69377d |= Integer.MIN_VALUE;
        return this.f69376c.m28126s(this);
    }
}
