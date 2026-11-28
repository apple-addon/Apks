package p215K2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19964F;

/* JADX INFO: renamed from: K2.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1$api$1", m24904f = "DataStoreImpl.kt", m24905l = {544, C13449BR.topTitle, C13449BR.totalTimeFormatted}, m24906m = "updateData")
public final class C3129k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f10137a;

    /* JADX INFO: renamed from: b */
    public Object f10138b;

    /* JADX INFO: renamed from: c */
    public Object f10139c;

    /* JADX INFO: renamed from: d */
    public C19964F f10140d;

    /* JADX INFO: renamed from: e */
    public C3133m f10141e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f10142f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C3131l.a f10143g;

    /* JADX INFO: renamed from: h */
    public int f10144h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3129k(C3131l.a aVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10143g = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10142f = obj;
        this.f10144h |= Integer.MIN_VALUE;
        return this.f10143g.mo4908a(null, this);
    }
}
