package p565b7;

import android.content.Context;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: b7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.HomeMediaProvider", m24904f = "HomeMediaProvider.kt", m24905l = {C13449BR.isTrackActionVisible}, m24906m = "createListenNowPersonalizedRadioStation")
public final class C9822c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9828i f35801a;

    /* JADX INFO: renamed from: b */
    public List f35802b;

    /* JADX INFO: renamed from: c */
    public Context f35803c;

    /* JADX INFO: renamed from: d */
    public ArrayList f35804d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f35805e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C9828i f35806f;

    /* JADX INFO: renamed from: g */
    public int f35807g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9822c(C9828i c9828i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35806f = c9828i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35805e = obj;
        this.f35807g |= Integer.MIN_VALUE;
        return this.f35806f.m14159a(null, this);
    }
}
