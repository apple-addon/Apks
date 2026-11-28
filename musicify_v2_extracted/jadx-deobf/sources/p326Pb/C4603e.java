package p326Pb;

import ai.C8541r;
import bi.C10086y;
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15326b;
import com.apple.android.music.storeapi.bplist.C15332h;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.ErrorCode;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.logging.Logger;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p087E.C0911a;
import p803oi.InterfaceC21233l;
import p883tb.C23314g;

/* JADX INFO: renamed from: Pb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4603e {

    /* JADX INFO: renamed from: Pb.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.utils.ExtensionsKt", m24904f = "Extensions.kt", m24905l = {126}, m24906m = "apiExceptionToOptional")
    public static final class a<T> extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f15558a;

        /* JADX INFO: renamed from: b */
        public int f15559b;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f15558a = obj;
            this.f15559b |= Integer.MIN_VALUE;
            return C4603e.m6901b(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m6900a(InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c) {
        C4602d c4602d;
        if (abstractC18775c instanceof C4602d) {
            c4602d = (C4602d) abstractC18775c;
            int i10 = c4602d.f15557b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4602d.f15557b = i10 - Integer.MIN_VALUE;
            } else {
                c4602d = new C4602d(abstractC18775c);
            }
        } else {
            c4602d = new C4602d(abstractC18775c);
        }
        Object objInvoke = c4602d.f15556a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4602d.f15557b;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objInvoke);
                c4602d.f15557b = 1;
                objInvoke = interfaceC21233l.invoke(c4602d);
                if (objInvoke == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objInvoke);
            }
            return (ErrorCode) objInvoke;
        } catch (C23314g e10) {
            return new ErrorCode(Error.HttpRequestFailed, e10.f77957a + " " + e10.getMessage(), (Integer) null, 4, (C19976g) null);
        } catch (Exception e11) {
            return new ErrorCode(Error.DefaultFailure, String.valueOf(e11.getMessage()), (Integer) null, 4, (C19976g) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final <T> Object m6901b(InterfaceC21233l<? super Continuation<? super T>, ? extends Object> interfaceC21233l, Continuation<? super T> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f15559b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f15559b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f15558a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f15559b;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            aVar.f15559b = 1;
            Object objInvoke = interfaceC21233l.invoke(aVar);
            return objInvoke == enumC18475a ? enumC18475a : objInvoke;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Map<String, Object> m6902c(InputStream responseBody) {
        C19981l.m26525g(responseBody, "responseBody");
        Logger logger = C15326b.f51932a;
        ArrayList arrayList = C15326b.m19189b(C0911a.m1582o(responseBody)).f51927a;
        int size = arrayList.size();
        C10086y c10086y = C10086y.f36820a;
        if (size > 0 && (arrayList.get(0) instanceof Map)) {
            Object obj = arrayList.get(0);
            Map<String, Object> map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                return map;
            }
        }
        return c10086y;
    }

    /* JADX INFO: renamed from: d */
    public static final Map<String, Object> m6903d(Response response) {
        C19981l.m26525g(response, "response");
        return m6904e(new ByteArrayInputStream(response.getBody()));
    }

    /* JADX INFO: renamed from: e */
    public static final Map<String, Object> m6904e(InputStream responseBody) {
        C19981l.m26525g(responseBody, "responseBody");
        C15325a c15325aM19207a = C15332h.m19207a(responseBody);
        int size = c15325aM19207a.f51927a.size();
        C10086y c10086y = C10086y.f36820a;
        if (size > 0) {
            ArrayList arrayList = c15325aM19207a.f51927a;
            if (arrayList.get(0) instanceof Map) {
                Object obj = arrayList.get(0);
                Map<String, Object> map = obj instanceof Map ? (Map) obj : null;
                if (map != null) {
                    return map;
                }
            }
        }
        return c10086y;
    }

    /* JADX INFO: renamed from: f */
    public static final byte[] m6905f(BytePointer bytePointer, long j10) {
        C19981l.m26525g(bytePointer, "<this>");
        if (j10 == 0) {
            return new byte[0];
        }
        bytePointer.position(0L).limit(j10);
        byte[] bArr = new byte[(int) j10];
        bytePointer.get(bArr);
        return bArr;
    }
}
