package com.apple.android.music.navigation.deeplink;

import ai.C8541r;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.model.CollectionItemView;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p195J3.C2448C;
import p292Nj.C4073Q0;
import p292Nj.C4076S0;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13387E {

    /* JADX INFO: renamed from: a */
    public static final C13387E f46821a = new C13387E();

    /* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f46822a;

        /* JADX INFO: renamed from: b */
        public final String f46823b;

        /* JADX INFO: renamed from: c */
        public final CollectionItemView f46824c;

        public a(String str, String str2, CollectionItemView collectionItemView) {
            this.f46822a = str;
            this.f46823b = str2;
            this.f46824c = collectionItemView;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f46822a, aVar.f46822a) && C19981l.m26521c(this.f46823b, aVar.f46823b) && C19981l.m26521c(this.f46824c, aVar.f46824c);
        }

        public final int hashCode() {
            return this.f46824c.hashCode() + C2448C.m3853a(this.f46822a.hashCode() * 31, 31, this.f46823b);
        }

        public final String toString() {
            return "ParentAlbum(id=" + this.f46822a + ", href=" + this.f46823b + ", song=" + this.f46824c + ")";
        }
    }

    static {
        C19965G.f64588a.mo26494b(C13387E.class).mo26515i();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m16984a(String str, ActivityC9033t activityC9033t, AbstractC18775c abstractC18775c) {
        C13389G c13389g;
        if (abstractC18775c instanceof C13389G) {
            c13389g = (C13389G) abstractC18775c;
            int i10 = c13389g.f46830c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c13389g.f46830c = i10 - Integer.MIN_VALUE;
            } else {
                c13389g = new C13389G(this, abstractC18775c);
            }
        } else {
            c13389g = new C13389G(this, abstractC18775c);
        }
        Object objM6183b = c13389g.f46828a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c13389g.f46830c;
        try {
            try {
                if (i11 == 0) {
                    C8541r.m11034b(objM6183b);
                    C13390H c13390h = new C13390H(str, activityC9033t, null);
                    c13389g.f46830c = 1;
                    objM6183b = C4076S0.m6183b(30000L, c13390h, c13389g);
                    if (objM6183b == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(objM6183b);
                }
                return (a) objM6183b;
            } catch (C4073Q0 | Exception unused) {
                return null;
            }
        } catch (CancellationException e10) {
            throw e10;
        }
    }
}
