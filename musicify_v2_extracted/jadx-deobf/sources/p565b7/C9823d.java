package p565b7;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: b7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.HomeMediaProvider", m24904f = "HomeMediaProvider.kt", m24905l = {67}, m24906m = "createListenNowQueueProvider")
public final class C9823d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public String f35808a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f35809b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9828i f35810c;

    /* JADX INFO: renamed from: d */
    public int f35811d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9823d(C9828i c9828i, Continuation<? super C9823d> continuation) {
        super(continuation);
        this.f35810c = c9828i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35809b = obj;
        this.f35811d |= Integer.MIN_VALUE;
        return this.f35810c.m14160b(null, null, null, null, this);
    }
}
