package tc;

import android.content.Context;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: tc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.radio.RadioWidget", m24904f = "RadioWidget.kt", m24905l = {50, 69}, m24906m = "provideGlance")
public final class C23315a extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Context f77961a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f77962b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23318d f77963c;

    /* JADX INFO: renamed from: d */
    public int f77964d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23315a(C23318d c23318d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f77963c = c23318d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f77962b = obj;
        this.f77964d |= Integer.MIN_VALUE;
        return this.f77963c.mo10643e(null, null, this);
    }
}
