package Pb;

import com.apple.android.music.storeapi.bplist.h;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.ErrorCode;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.logging.Logger;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import org.bytedeco.javacpp.BytePointer;
import p020ai.r;
import p042bi.y;
import p308oi.l;
import p400tb.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.utils.ExtensionsKt", f = "Extensions.kt", l = {126}, m = "apiExceptionToOptional")
    public static final class a<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15369b;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f15368a = obj;
            this.f15369b |= Integer.MIN_VALUE;
            return e.b(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(l lVar, p150gi.c cVar) {
        d dVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f15367b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f15367b = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(cVar);
            }
        } else {
            dVar = new d(cVar);
        }
        Object objInvoke = dVar.f15366a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f15367b;
        try {
            if (i11 == 0) {
                r.b(objInvoke);
                dVar.f15367b = 1;
                objInvoke = lVar.invoke(dVar);
                if (objInvoke == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objInvoke);
            }
            return (ErrorCode) objInvoke;
        } catch (g e10) {
            return new ErrorCode(Error.HttpRequestFailed, e10.f76212a + " " + e10.getMessage(), (Integer) null, 4, (C5263g) null);
        } catch (Exception e11) {
            return new ErrorCode(Error.DefaultFailure, String.valueOf(e11.getMessage()), (Integer) null, 4, (C5263g) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object b(l<? super Continuation<? super T>, ? extends Object> lVar, Continuation<? super T> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f15369b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f15369b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f15368a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f15369b;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            aVar.f15369b = 1;
            Object objInvoke = lVar.invoke(aVar);
            return objInvoke == aVar2 ? aVar2 : objInvoke;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Map<String, Object> c(InputStream responseBody) {
        kotlin.jvm.internal.l.g(responseBody, "responseBody");
        Logger logger = com.apple.android.music.storeapi.bplist.b.f50561a;
        ArrayList arrayList = com.apple.android.music.storeapi.bplist.b.b(E.a.o(responseBody)).f50556a;
        int size = arrayList.size();
        y yVar = y.f36259a;
        if (size > 0 && (arrayList.get(0) instanceof Map)) {
            Object obj = arrayList.get(0);
            Map<String, Object> map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                return map;
            }
        }
        return yVar;
    }

    public static final Map<String, Object> d(Response response) {
        kotlin.jvm.internal.l.g(response, "response");
        return e(new ByteArrayInputStream(response.getBody()));
    }

    public static final Map<String, Object> e(InputStream responseBody) {
        kotlin.jvm.internal.l.g(responseBody, "responseBody");
        com.apple.android.music.storeapi.bplist.a aVarA = h.a(responseBody);
        int size = aVarA.f50556a.size();
        y yVar = y.f36259a;
        if (size > 0) {
            ArrayList arrayList = aVarA.f50556a;
            if (arrayList.get(0) instanceof Map) {
                Object obj = arrayList.get(0);
                Map<String, Object> map = obj instanceof Map ? (Map) obj : null;
                if (map != null) {
                    return map;
                }
            }
        }
        return yVar;
    }

    public static final byte[] f(BytePointer bytePointer, long j10) {
        kotlin.jvm.internal.l.g(bytePointer, "<this>");
        if (j10 == 0) {
            return new byte[0];
        }
        bytePointer.position(0L).limit(j10);
        byte[] bArr = new byte[(int) j10];
        bytePointer.get(bArr);
        return bArr;
    }
}
