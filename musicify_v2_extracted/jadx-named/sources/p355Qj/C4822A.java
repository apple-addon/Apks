package p355Qj;

import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19964F;

/* JADX INFO: renamed from: Qj.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", m24904f = "Errors.kt", m24905l = {C13449BR.genre}, m24906m = "catchImpl")
public final class C4822A<T> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19964F f16116a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f16117b;

    /* JADX INFO: renamed from: c */
    public int f16118c;

    public C4822A() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f16117b = obj;
        this.f16118c |= Integer.MIN_VALUE;
        return C12947Q0.m16679i(null, null, this);
    }
}
