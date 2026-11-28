package androidx.glance.appwidget;

import Nj.C;
import Nj.G;
import Nj.H;
import Nj.Y;
import Uj.q;
import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/glance/appwidget/AsyncRequestWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", CarrierLinkQueryParameters.ADAM_ID, "glance-appwidget"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AsyncRequestWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oj.e f31166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p049c3.b f31167b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final androidx.glance.appwidget.a a(String str) throws IllegalAccessException, InstantiationException, InvocationTargetException {
            Object objNewInstance = Class.forName(str).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            if (objNewInstance instanceof androidx.glance.appwidget.a) {
                return (androidx.glance.appwidget.a) objNewInstance;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.glance.appwidget.AsyncRequestWorker$doWork$2", f = "AsyncRequestWorker.kt", l = {62, 68, 74, 79, 88, 93}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements p<G, Continuation<? super androidx.work.c.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f31169b;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = AsyncRequestWorker.this.new b(continuation);
            bVar.f31169b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super androidx.work.c.a> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0047, code lost:
        
            if (r3.d(r2, r9, r1, r8) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
        
            if (r3.a(r2, r9, r1, r8) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00a1, code lost:
        
            if (r3.b(r2, r3, r4, r5, r8) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0111, code lost:
        
            if (r8 == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0133, code lost:
        
            if (r8.a(r8) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0184, code lost:
        
            if (r1.c(r2, r9, r4, r8, r8) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0186, code lost:
        
            return r0;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.ClassNotFoundException, java.lang.reflect.InvocationTargetException {
            /*
                Method dump skipped, instruction units count: 416
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.AsyncRequestWorker.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public AsyncRequestWorker(Context context, WorkerParameters workerParameters) {
        byte[] bArr;
        Object[] objArr;
        super(context, workerParameters);
        Xj.c cVar = Y.f13596a;
        this.f31166a = q.f22955a;
        androidx.work.b bVar = workerParameters.f34037b;
        bVar.getClass();
        Object obj = bVar.f34063a.get("request");
        if (!(obj instanceof Object[]) || (objArr = (Object[]) obj) == null) {
            bArr = null;
        } else {
            int length = objArr.length;
            bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                Object obj2 = objArr[i10];
                if (obj2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Byte");
                }
                bArr[i10] = ((Byte) obj2).byteValue();
            }
        }
        this.f31167b = p049c3.b.J(bArr);
    }

    @Override // androidx.work.CoroutineWorker
    public final Object doWork(Continuation<? super androidx.work.c.a> continuation) {
        return H.e(new b(null), continuation);
    }

    @Override // androidx.work.CoroutineWorker
    public final C getCoroutineContext() {
        return this.f31166a;
    }
}
