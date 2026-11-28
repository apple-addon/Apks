package com.apple.android.music.radio2;

import p082Dg.C0864h;
import p829q8.AbstractC22088Me;
import vg.C23807z;

/* JADX INFO: renamed from: com.apple.android.music.radio2.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC14258s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f49516a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f49517b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f49518c;

    public /* synthetic */ RunnableC14258s(Object obj, int i10, Object obj2) {
        this.f49516a = i10;
        this.f49517b = obj;
        this.f49518c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f49516a) {
            case 0:
                AbstractC22088Me abstractC22088Me = (AbstractC22088Me) this.f49518c;
                Integer numValueOf = Integer.valueOf(abstractC22088Me.f72293b0.getLineCount());
                RadioEpoxyController.C14194M c14194m = (RadioEpoxyController.C14194M) this.f49517b;
                c14194m.f49338b = numValueOf;
                if (c14194m.f49337a != null) {
                    c14194m.m17685a(abstractC22088Me);
                }
                break;
            default:
                ((C23807z) this.f49517b).m30168a((C0864h) this.f49518c);
                break;
        }
    }
}
