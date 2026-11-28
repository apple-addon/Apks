package com.apple.android.music.utils;

import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.library3.C3682e;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Objects;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
public final class StoreListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SingleLiveEventObservable<G7.a> f51171a = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SingleLiveEventObservable<b> f51172b = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SingleLiveEventObservable<Error> f51173c = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SingleLiveEventObservable<a> f51176f = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final SingleLiveEventObservable<c> f51177g = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SingleLiveEventObservable<G7.a.b> f51174d = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SingleLiveEventObservable<I7.b> f51178h = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final MutableLiveData f51179i = new MutableLiveData();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SingleLiveEventObservable<Boolean> f51180j = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final MutableLiveData<Boolean> f51181k = new MutableLiveData<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SingleLiveEventObservable<G7.a.C0056a> f51175e = new SingleLiveEventObservable<>();
    public static final SingleLiveEventObservable<Intent> l = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final SingleLiveEventObservable<Boolean> f51182m = new SingleLiveEventObservable<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a DISMISS_DIALOGS;
        public static final a DISMISS_SIGNIN_DIALOG;
        public static final a SIGN_IN_CANCELLED;

        static {
            a aVar = new a("SIGN_IN_CANCELLED", 0);
            SIGN_IN_CANCELLED = aVar;
            a aVar2 = new a("DISMISS_SIGNIN_DIALOG", 1);
            DISMISS_SIGNIN_DIALOG = aVar2;
            a aVar3 = new a("DISMISS_DIALOGS", 2);
            DISMISS_DIALOGS = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bundle f51183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f51184b;

        public c() {
            this(null);
        }

        public c(Bundle bundle) {
            this.f51183a = bundle;
        }
    }

    public static void a(androidx.lifecycle.C owner) {
        kotlin.jvm.internal.l.g(owner, "owner");
        SingleLiveEventObservable<G7.a> singleLiveEventObservable = f51171a;
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.removeObservers(owner);
        }
        SingleLiveEventObservable<c> singleLiveEventObservable2 = f51177g;
        if (singleLiveEventObservable2 != null) {
            singleLiveEventObservable2.removeObservers(owner);
        }
        SingleLiveEventObservable<Error> singleLiveEventObservable3 = f51173c;
        if (singleLiveEventObservable3 != null) {
            singleLiveEventObservable3.removeObservers(owner);
        }
        SingleLiveEventObservable<b> singleLiveEventObservable4 = f51172b;
        if (singleLiveEventObservable4 != null) {
            singleLiveEventObservable4.removeObservers(owner);
        }
        SingleLiveEventObservable<a> singleLiveEventObservable5 = f51176f;
        if (singleLiveEventObservable5 != null) {
            singleLiveEventObservable5.removeObservers(owner);
        }
        SingleLiveEventObservable<G7.a.b> singleLiveEventObservable6 = f51174d;
        if (singleLiveEventObservable6 != null) {
            singleLiveEventObservable6.removeObservers(owner);
        }
        SingleLiveEventObservable<I7.b> singleLiveEventObservable7 = f51178h;
        if (singleLiveEventObservable7 != null) {
            singleLiveEventObservable7.removeObservers(owner);
        }
        MutableLiveData mutableLiveData = f51179i;
        if (mutableLiveData != null) {
            mutableLiveData.removeObservers(owner);
        }
        SingleLiveEventObservable<Boolean> singleLiveEventObservable8 = f51180j;
        if (singleLiveEventObservable8 != null) {
            singleLiveEventObservable8.removeObservers(owner);
        }
        SingleLiveEventObservable<G7.a.C0056a> singleLiveEventObservable9 = f51175e;
        if (singleLiveEventObservable9 != null) {
            singleLiveEventObservable9.removeObserver(new StoreListener$sam$androidx_lifecycle_Observer$0(new C3682e(owner, 2)));
        }
        SingleLiveEventObservable<Intent> singleLiveEventObservable10 = l;
        if (singleLiveEventObservable10 != null) {
            singleLiveEventObservable10.removeObserver(new StoreListener$sam$androidx_lifecycle_Observer$0(new K.F(owner, 4)));
        }
        SingleLiveEventObservable<Boolean> singleLiveEventObservable11 = f51182m;
        if (singleLiveEventObservable11 != null) {
            singleLiveEventObservable11.removeObserver(new StoreListener$sam$androidx_lifecycle_Observer$0(new E8.a(owner, 5)));
        }
    }

    public static void b(G7.a aVar) {
        SingleLiveEventObservable<G7.a> singleLiveEventObservable = f51171a;
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.hasActiveObservers();
        }
        aVar.toString();
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.postEvent(aVar);
        }
    }

    @InterfaceC2824d
    public static void c(c cVar) {
        Objects.toString(cVar.f51183a);
        SingleLiveEventObservable<c> singleLiveEventObservable = f51177g;
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.postEvent(cVar);
        }
    }
}
