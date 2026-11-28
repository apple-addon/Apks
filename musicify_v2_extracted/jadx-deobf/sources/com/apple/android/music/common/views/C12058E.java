package com.apple.android.music.common.views;

import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20680V;
import mh.C20685d;
import mh.C20687f;
import mh.C20692k;
import mh.C20707z;
import mh.InterfaceC20698q;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.common.views.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12058E implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43473a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f43474b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f43475c;

    public /* synthetic */ C12058E(Object obj, int i10, Object obj2) {
        this.f43473a = i10;
        this.f43474b = obj;
        this.f43475c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f43473a) {
            case 0:
                ((MutableLiveData) this.f43474b).removeObserver((AwaitViewSuspendablesKt$awaitValue$4$observer$1) this.f43475c);
                break;
            default:
                InterfaceC7568e record = (InterfaceC7568e) obj;
                C19981l.m26525g(record, "$this$record");
                C20680V c20680v = (C20680V) this.f43475c;
                C20692k c20692k = c20680v.f67198a;
                c20692k.getClass();
                InterfaceC20698q.a aVar = c20680v.f67198a.f67238i0;
                C20685d.m27235c(record, (C20707z) this.f43474b, c20692k, 0L, record.mo10050c(), aVar != null ? C20687f.m27236a(aVar) : null);
                break;
        }
        return Unit.f64582a;
    }
}
