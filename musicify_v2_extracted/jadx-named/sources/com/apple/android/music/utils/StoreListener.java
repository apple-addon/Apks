package com.apple.android.music.utils;

import ai.InterfaceC8527d;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.library3.C12977e;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p096E8.C1030a;
import p137G7.C1573a;
import p178I7.C2315b;
import p212K.C2951F;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
public final class StoreListener {

    /* JADX INFO: renamed from: a */
    public static final SingleLiveEventObservable<C1573a> f52551a = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: b */
    public static final SingleLiveEventObservable<C15522b> f52552b = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: c */
    public static final SingleLiveEventObservable<Error> f52553c = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: f */
    public static final SingleLiveEventObservable<EnumC15521a> f52556f = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: g */
    public static final SingleLiveEventObservable<C15523c> f52557g = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: d */
    public static final SingleLiveEventObservable<C1573a.b> f52554d = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: h */
    public static final SingleLiveEventObservable<C2315b> f52558h = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: i */
    public static final MutableLiveData f52559i = new MutableLiveData();

    /* JADX INFO: renamed from: j */
    public static final SingleLiveEventObservable<Boolean> f52560j = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: k */
    public static final MutableLiveData<Boolean> f52561k = new MutableLiveData<>();

    /* JADX INFO: renamed from: e */
    public static final SingleLiveEventObservable<C1573a.a> f52555e = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: l */
    public static final SingleLiveEventObservable<Intent> f52562l = new SingleLiveEventObservable<>();

    /* JADX INFO: renamed from: m */
    public static final SingleLiveEventObservable<Boolean> f52563m = new SingleLiveEventObservable<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.StoreListener$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC15521a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC15521a[] $VALUES;
        public static final EnumC15521a DISMISS_DIALOGS;
        public static final EnumC15521a DISMISS_SIGNIN_DIALOG;
        public static final EnumC15521a SIGN_IN_CANCELLED;

        static {
            EnumC15521a enumC15521a = new EnumC15521a("SIGN_IN_CANCELLED", 0);
            SIGN_IN_CANCELLED = enumC15521a;
            EnumC15521a enumC15521a2 = new EnumC15521a("DISMISS_SIGNIN_DIALOG", 1);
            DISMISS_SIGNIN_DIALOG = enumC15521a2;
            EnumC15521a enumC15521a3 = new EnumC15521a("DISMISS_DIALOGS", 2);
            DISMISS_DIALOGS = enumC15521a3;
            EnumC15521a[] enumC15521aArr = {enumC15521a, enumC15521a2, enumC15521a3};
            $VALUES = enumC15521aArr;
            $ENTRIES = C17167h0.m21477e(enumC15521aArr);
        }

        public EnumC15521a() {
            throw null;
        }

        public static EnumC15521a valueOf(String str) {
            return (EnumC15521a) Enum.valueOf(EnumC15521a.class, str);
        }

        public static EnumC15521a[] values() {
            return (EnumC15521a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.StoreListener$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15522b {
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.StoreListener$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15523c {

        /* JADX INFO: renamed from: a */
        public final Bundle f52564a;

        /* JADX INFO: renamed from: b */
        public boolean f52565b;

        public C15523c() {
            this(null);
        }

        public C15523c(Bundle bundle) {
            this.f52564a = bundle;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m19377a(InterfaceC9131C owner) {
        C19981l.m26525g(owner, "owner");
        SingleLiveEventObservable<C1573a> singleLiveEventObservable = f52551a;
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.removeObservers(owner);
        }
        SingleLiveEventObservable<C15523c> singleLiveEventObservable2 = f52557g;
        if (singleLiveEventObservable2 != null) {
            singleLiveEventObservable2.removeObservers(owner);
        }
        SingleLiveEventObservable<Error> singleLiveEventObservable3 = f52553c;
        if (singleLiveEventObservable3 != null) {
            singleLiveEventObservable3.removeObservers(owner);
        }
        SingleLiveEventObservable<C15522b> singleLiveEventObservable4 = f52552b;
        if (singleLiveEventObservable4 != null) {
            singleLiveEventObservable4.removeObservers(owner);
        }
        SingleLiveEventObservable<EnumC15521a> singleLiveEventObservable5 = f52556f;
        if (singleLiveEventObservable5 != null) {
            singleLiveEventObservable5.removeObservers(owner);
        }
        SingleLiveEventObservable<C1573a.b> singleLiveEventObservable6 = f52554d;
        if (singleLiveEventObservable6 != null) {
            singleLiveEventObservable6.removeObservers(owner);
        }
        SingleLiveEventObservable<C2315b> singleLiveEventObservable7 = f52558h;
        if (singleLiveEventObservable7 != null) {
            singleLiveEventObservable7.removeObservers(owner);
        }
        MutableLiveData mutableLiveData = f52559i;
        if (mutableLiveData != null) {
            mutableLiveData.removeObservers(owner);
        }
        SingleLiveEventObservable<Boolean> singleLiveEventObservable8 = f52560j;
        if (singleLiveEventObservable8 != null) {
            singleLiveEventObservable8.removeObservers(owner);
        }
        SingleLiveEventObservable<C1573a.a> singleLiveEventObservable9 = f52555e;
        if (singleLiveEventObservable9 != null) {
            singleLiveEventObservable9.removeObserver(new StoreListener$sam$androidx_lifecycle_Observer$0(new C12977e(owner, 2)));
        }
        SingleLiveEventObservable<Intent> singleLiveEventObservable10 = f52562l;
        if (singleLiveEventObservable10 != null) {
            singleLiveEventObservable10.removeObserver(new StoreListener$sam$androidx_lifecycle_Observer$0(new C2951F(owner, 4)));
        }
        SingleLiveEventObservable<Boolean> singleLiveEventObservable11 = f52563m;
        if (singleLiveEventObservable11 != null) {
            singleLiveEventObservable11.removeObserver(new StoreListener$sam$androidx_lifecycle_Observer$0(new C1030a(owner, 5)));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m19378b(C1573a c1573a) {
        SingleLiveEventObservable<C1573a> singleLiveEventObservable = f52551a;
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.hasActiveObservers();
        }
        c1573a.toString();
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.postEvent(c1573a);
        }
    }

    @InterfaceC8527d
    /* JADX INFO: renamed from: c */
    public static void m19379c(C15523c c15523c) {
        Objects.toString(c15523c.f52564a);
        SingleLiveEventObservable<C15523c> singleLiveEventObservable = f52557g;
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.postEvent(c15523c);
        }
    }
}
