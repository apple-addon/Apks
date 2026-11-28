package com.airbnb.epoxy;

import androidx.recyclerview.widget.C9444m;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.airbnb.epoxy.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC10412c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10418e.a f38050a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f38051b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10430k f38052c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArrayList f38053d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C10418e f38054e;

    public RunnableC10412c(C10418e c10418e, C10418e.a aVar, int i10, C10430k c10430k, ArrayList arrayList) {
        this.f38054e = c10418e;
        this.f38050a = aVar;
        this.f38051b = i10;
        this.f38052c = c10430k;
        this.f38053d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9444m.d dVarM13731a = C9444m.m13731a(this.f38050a);
        ArrayList arrayList = this.f38053d;
        C10430k c10430k = this.f38052c;
        C10438o c10438o = new C10438o(arrayList, c10430k, dVarM13731a);
        C10418e c10418e = this.f38054e;
        c10418e.getClass();
        C10404W.f38026c.execute(new RunnableC10414d(c10418e, c10430k, this.f38051b, c10438o));
    }
}
