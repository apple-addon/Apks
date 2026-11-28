package p565b7;

import android.os.Bundle;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: b7.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.MediaItemGenerator", m24904f = "MediaItemGenerator.kt", m24905l = {124}, m24906m = "convertMediaEntities")
public final class C9798C extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9803H f35661a;

    /* JADX INFO: renamed from: b */
    public Bundle f35662b;

    /* JADX INFO: renamed from: c */
    public List f35663c;

    /* JADX INFO: renamed from: d */
    public ArrayList f35664d;

    /* JADX INFO: renamed from: e */
    public Iterator f35665e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f35666f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C9803H f35667g;

    /* JADX INFO: renamed from: h */
    public int f35668h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9798C(C9803H c9803h, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35667g = c9803h;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35666f = obj;
        this.f35668h |= Integer.MIN_VALUE;
        return this.f35667g.m14136c(null, null, null, this);
    }
}
