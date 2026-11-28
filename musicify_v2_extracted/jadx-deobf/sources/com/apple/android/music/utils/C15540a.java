package com.apple.android.music.utils;

import ai.C8541r;
import android.net.Uri;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p011Ab.C0113b;
import p067D1.C0767v;

/* JADX INFO: renamed from: com.apple.android.music.utils.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15540a {

    /* JADX INFO: renamed from: c */
    public static C15540a f52596c;

    /* JADX INFO: renamed from: a */
    public List<String> f52597a;

    /* JADX INFO: renamed from: b */
    public String f52598b;

    /* JADX INFO: renamed from: com.apple.android.music.utils.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C15540a m19388a() {
            synchronized (C19965G.f64588a.mo26494b(C15540a.class)) {
                try {
                    if (C15540a.f52596c == null) {
                        C15540a.f52596c = new C15540a();
                    }
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C15540a c15540a = C15540a.f52596c;
            if (c15540a != null) {
                return c15540a;
            }
            C19981l.m26531m("INSTANCE");
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.utils.AffiliateProcessor", m24904f = "AffiliateProcessor.kt", m24905l = {42, 59}, m24906m = "populateRedirectParams")
    public static final class b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public Object f52599a;

        /* JADX INFO: renamed from: b */
        public String f52600b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f52601c;

        /* JADX INFO: renamed from: e */
        public int f52603e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f52601c = obj;
            this.f52603e |= Integer.MIN_VALUE;
            return C15540a.this.m19387c(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m19385a(String str, AbstractC18775c abstractC18775c) throws Exception {
        C15543b c15543b;
        if (abstractC18775c instanceof C15543b) {
            c15543b = (C15543b) abstractC18775c;
            int i10 = c15543b.f52614c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15543b.f52614c = i10 - Integer.MIN_VALUE;
            } else {
                c15543b = new C15543b(this, abstractC18775c);
            }
        } else {
            c15543b = new C15543b(this, abstractC18775c);
        }
        Object objM244a = c15543b.f52612a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15543b.f52614c;
        if (i11 == 0) {
            C8541r.m11034b(objM244a);
            C0767v.m1394e();
            String str2 = this.f52598b;
            C19981l.m26522d(str2);
            c15543b.f52614c = 1;
            objM244a = C0113b.m244a(str2, str, c15543b);
            if (objM244a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM244a);
        }
        ProcessRedirectUrlResponse processRedirectUrlResponse = (ProcessRedirectUrlResponse) objM244a;
        String redirectUrl = processRedirectUrlResponse.getRedirectUrl();
        processRedirectUrlResponse.getSetCookies().size();
        return redirectUrl;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m19386b(String str) {
        Uri uri = Uri.parse(str);
        C19981l.m26524f(uri, "parse(...)");
        List<String> list = this.f52597a;
        if (list == null) {
            return false;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Objects.toString(list);
        Objects.toString(queryParameterNames);
        for (String str2 : uri.getQueryParameterNames()) {
            List<String> list2 = this.f52597a;
            C19981l.m26522d(list2);
            if (list2.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m19387c(String str, Continuation<? super String> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f52603e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f52603e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objM26789b = bVar.f52601c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = bVar.f52603e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM26789b);
                C20307b c20307bM1394e = C0767v.m1394e();
                bVar.f52599a = this;
                bVar.f52600b = str;
                bVar.f52603e = 1;
                objM26789b = C20307b.m26789b(c20307bM1394e, null, bVar, 3);
                if (objM26789b == enumC18475a) {
                }
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM26789b);
                return objM26789b;
            }
            str = bVar.f52600b;
            this = (C15540a) bVar.f52599a;
            C8541r.m11034b(objM26789b);
            Map mapDictionaryValueForKey = ((Bag) objM26789b).dictionaryValueForKey("processRedirectUrl");
            if (mapDictionaryValueForKey != null) {
                this.f52598b = (String) mapDictionaryValueForKey.get("endpoint");
                this.f52597a = (List) mapDictionaryValueForKey.get("whitelistedQueryParams");
            }
            if (this.m19386b(str)) {
                bVar.f52599a = str;
                bVar.f52600b = null;
                bVar.f52603e = 2;
                Object objM19385a = this.m19385a(str, bVar);
                return objM19385a == enumC18475a ? enumC18475a : objM19385a;
            }
        } catch (Exception unused) {
        }
        return str;
    }
}
