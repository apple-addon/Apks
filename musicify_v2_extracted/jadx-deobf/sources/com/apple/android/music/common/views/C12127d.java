package com.apple.android.music.common.views;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12127d implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecyclerView f43779a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12129e f43780b;

    public C12127d(RecyclerView recyclerView, C12129e c12129e) {
        this.f43779a = recyclerView;
        this.f43780b = c12129e;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        C12129e c12129e = this.f43780b;
        ArrayList arrayList = this.f43779a.f33687i0;
        if (arrayList != null) {
            arrayList.remove(c12129e);
        }
        return Unit.f64582a;
    }
}
