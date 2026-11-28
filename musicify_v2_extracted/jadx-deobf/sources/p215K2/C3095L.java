package p215K2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.io.FileInputStream;

/* JADX INFO: renamed from: K2.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.FileReadScope", m24904f = "FileStorage.kt", m24905l = {C13449BR.hideDivider, C13449BR.highlighted}, m24906m = "readData$suspendImpl")
public final class C3095L<T> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f10041a;

    /* JADX INFO: renamed from: b */
    public FileInputStream f10042b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10043c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3096M<T> f10044d;

    /* JADX INFO: renamed from: e */
    public int f10045e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3095L(C3096M c3096m, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10044d = c3096m;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10043c = obj;
        this.f10045e |= Integer.MIN_VALUE;
        return C3096M.m4902f(this.f10044d, this);
    }
}
