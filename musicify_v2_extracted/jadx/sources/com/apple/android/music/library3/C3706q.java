package com.apple.android.music.library3;

import java.util.List;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: com.apple.android.music.library3.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3706q implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f44754b;

    public /* synthetic */ C3706q(Object obj, int i10) {
        this.f44753a = i10;
        this.f44754b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f44753a) {
            case 0:
                ((List) this.f44754b).get(((Number) obj).intValue());
                return null;
            default:
                AbstractC6333z abstractC6333z = (AbstractC6333z) obj;
                kotlin.jvm.internal.l.d(abstractC6333z);
                return ((p308oi.l) this.f44754b).invoke(abstractC6333z).toString();
        }
    }
}
