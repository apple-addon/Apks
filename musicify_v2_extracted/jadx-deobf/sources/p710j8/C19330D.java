package p710j8;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: j8.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.LocationOptionUtil", m24904f = "LocationOptionUtil.kt", m24905l = {80}, m24906m = "fetchBulkReverseGeocode")
public final class C19330D extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public List f61820a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f61821b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19336J f61822c;

    /* JADX INFO: renamed from: d */
    public int f61823d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19330D(C19336J c19336j, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61822c = c19336j;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61821b = obj;
        this.f61823d |= Integer.MIN_VALUE;
        C19336J c19336j = C19336J.f61848a;
        return this.f61822c.m25653b(null, this);
    }
}
