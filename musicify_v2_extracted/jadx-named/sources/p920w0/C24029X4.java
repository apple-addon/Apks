package p920w0;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;
import p537Zj.InterfaceC8346a;

/* JADX INFO: renamed from: w0.X4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.SnackbarHostState", m24904f = "SnackbarHost.kt", m24905l = {C13449BR.symbolImageRes, C13449BR.textColor}, m24906m = "showSnackbar")
public final class C24029X4 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC24131k5 f80552a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8346a f80553b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f80554c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24022W4 f80555d;

    /* JADX INFO: renamed from: e */
    public int f80556e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24029X4(C24022W4 c24022w4, Continuation<? super C24029X4> continuation) {
        super(continuation);
        this.f80555d = c24022w4;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f80554c = obj;
        this.f80556e |= Integer.MIN_VALUE;
        return this.f80555d.m30351a(null, this);
    }
}
