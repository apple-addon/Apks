package com.airbnb.epoxy;

import androidx.recyclerview.widget.C9433b;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.airbnb.epoxy.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC10414d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10430k f38055a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f38056b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10438o f38057c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C10418e f38058d;

    public RunnableC10414d(C10418e c10418e, C10430k c10430k, int i10, C10438o c10438o) {
        this.f38058d = c10418e;
        this.f38055a = c10430k;
        this.f38056b = i10;
        this.f38057c = c10438o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10430k c10430k = this.f38055a;
        int i10 = this.f38056b;
        C10418e c10418e = this.f38058d;
        boolean zM14942b = c10418e.m14942b(i10, c10430k);
        C10438o c10438o = this.f38057c;
        if (c10438o == null || !zM14942b) {
            return;
        }
        C10451s c10451s = c10418e.f38063b;
        c10451s.getClass();
        c10451s.f38124l = c10438o.f38098b.size();
        C10409a0 c10409a0 = c10451s.f38121i;
        c10409a0.f38049a = true;
        c10438o.m14962a(new C9433b(c10451s));
        c10409a0.f38049a = false;
        ArrayList arrayList = c10451s.f38125m;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((InterfaceC10413c0) arrayList.get(size)).mo14940a(c10438o);
        }
    }
}
