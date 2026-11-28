package p215K2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: K2.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.FileStorageConnection", m24904f = "FileStorage.kt", m24905l = {C13449BR.isDescriptionEnabled, C13449BR.drawableResId}, m24906m = "writeScope")
public final class C3101S extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C3102T f10063a;

    /* JADX INFO: renamed from: b */
    public Object f10064b;

    /* JADX INFO: renamed from: c */
    public Object f10065c;

    /* JADX INFO: renamed from: d */
    public C3104V f10066d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f10067e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C3102T<Object> f10068f;

    /* JADX INFO: renamed from: g */
    public int f10069g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3101S(C3102T c3102t, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10068f = c3102t;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10067e = obj;
        this.f10069g |= Integer.MIN_VALUE;
        return this.f10068f.mo4904a(null, this);
    }
}
