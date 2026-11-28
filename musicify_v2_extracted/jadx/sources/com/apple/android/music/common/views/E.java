package com.apple.android.music.common.views;

import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import p268mh.C5507d;
import p268mh.C5509f;
import p268mh.C5514k;
import p268mh.InterfaceC5520q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42277c;

    public /* synthetic */ E(Object obj, int i10, Object obj2) {
        this.f42275a = i10;
        this.f42276b = obj;
        this.f42277c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f42275a) {
            case 0:
                ((MutableLiveData) this.f42276b).removeObserver((AwaitViewSuspendablesKt$awaitValue$4$observer$1) this.f42277c);
                break;
            default:
                X0.e record = (X0.e) obj;
                kotlin.jvm.internal.l.g(record, "$this$record");
                p268mh.V v9 = (p268mh.V) this.f42277c;
                C5514k c5514k = v9.f65542a;
                c5514k.getClass();
                InterfaceC5520q.a aVar = v9.f65542a.f65582i0;
                C5507d.c(record, (p268mh.z) this.f42276b, c5514k, 0L, record.c(), aVar != null ? C5509f.a(aVar) : null);
                break;
        }
        return Unit.f62964a;
    }
}
