package androidx.glance.appwidget;

import ai.C8541r;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver;
import androidx.glance.appwidget.protobuf.AbstractC9094i;
import androidx.glance.appwidget.protobuf.C9123z;
import androidx.work.AbstractC9554c;
import androidx.work.C9553b;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import bi.C10083v;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.AbstractC4044C;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p520Z2.C8128j0;
import p542a3.InterfaceC8388a;
import p574c3.C10122b;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m26487d2 = {"Landroidx/glance/appwidget/AsyncRequestWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", CarrierLinkQueryParameters.ADAM_ID, "glance-appwidget"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class AsyncRequestWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a */
    public final AbstractC4538e f31629a;

    /* JADX INFO: renamed from: b */
    public final C10122b f31630b;

    /* JADX INFO: renamed from: androidx.glance.appwidget.AsyncRequestWorker$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9040a {
        /* JADX INFO: renamed from: a */
        public static final AbstractC9045a m12357a(String str) throws IllegalAccessException, InstantiationException, InvocationTargetException {
            Object objNewInstance = Class.forName(str).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            if (objNewInstance instanceof AbstractC9045a) {
                return (AbstractC9045a) objNewInstance;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.AsyncRequestWorker$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.glance.appwidget.AsyncRequestWorker$doWork$2", m24904f = "AsyncRequestWorker.kt", m24905l = {62, 68, 74, 79, 88, 93}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class C9041b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC9554c.a>, Object> {

        /* JADX INFO: renamed from: a */
        public int f31631a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f31632b;

        public C9041b(Continuation<? super C9041b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C9041b c9041b = AsyncRequestWorker.this.new C9041b(continuation);
            c9041b.f31632b = obj;
            return c9041b;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC9554c.a> continuation) {
            return ((C9041b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0047, code lost:
        
            if (r3.m12364d(r2, r9, r1, r8) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
        
            if (r3.m12361a(r2, r9, r1, r8) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00a1, code lost:
        
            if (r3.m12362b(r2, r3, r4, r5, r8) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0111, code lost:
        
            if (r8 == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0133, code lost:
        
            if (r8.m10649a(r8) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0184, code lost:
        
            if (r1.m12363c(r2, r9, r4, r8, r8) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0186, code lost:
        
            return r0;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
            byte[] bArr;
            byte[] bArr2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            switch (this.f31631a) {
                case 0:
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f31632b;
                    AsyncRequestWorker asyncRequestWorker = AsyncRequestWorker.this;
                    C10122b c10122b = asyncRequestWorker.f31630b;
                    if (c10122b.m14597H()) {
                        C10122b.g gVarM14591B = c10122b.m14591B();
                        AbstractC9045a abstractC9045aM12357a = C9040a.m12357a(gVarM14591B.m14642v());
                        if (abstractC9045aM12357a != null) {
                            Context applicationContext = asyncRequestWorker.getApplicationContext();
                            int[] iArrM14425L0 = C10083v.m14425L0(gVarM14591B.m14641t());
                            this.f31631a = 1;
                        }
                    } else if (c10122b.m14592C()) {
                        C10122b.b bVarM14598x = c10122b.m14598x();
                        AbstractC9045a abstractC9045aM12357a2 = C9040a.m12357a(bVarM14598x.m14607v());
                        if (abstractC9045aM12357a2 != null) {
                            Context applicationContext2 = asyncRequestWorker.getApplicationContext();
                            int[] iArrM14425L1 = C10083v.m14425L0(bVarM14598x.m14606t());
                            this.f31631a = 2;
                        }
                    } else if (c10122b.m14593D()) {
                        C10122b.c cVarM14599y = c10122b.m14599y();
                        AbstractC9045a abstractC9045aM12357a3 = C9040a.m12357a(cVarM14599y.m14616x());
                        if (abstractC9045aM12357a3 != null) {
                            Context applicationContext3 = asyncRequestWorker.getApplicationContext();
                            int iM14615v = cVarM14599y.m14615v();
                            String strM14614u = cVarM14599y.m14614u();
                            this.f31631a = 3;
                        }
                    } else if (c10122b.m14596G()) {
                        C10122b.f fVarM14590A = c10122b.m14590A();
                        asyncRequestWorker.getApplicationContext();
                        String strM14635v = fVarM14590A.m14635v();
                        AbstractC9094i abstractC9094iM14634u = fVarM14590A.m14634u();
                        int size = abstractC9094iM14634u.size();
                        if (size == 0) {
                            bArr2 = C9123z.f31855b;
                        } else {
                            byte[] bArr3 = new byte[size];
                            abstractC9094iM14634u.mo12527g(size, bArr3);
                            bArr2 = bArr3;
                        }
                        int i10 = ActionCallbackBroadcastReceiver.f31671a;
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.unmarshall(bArr2, 0, bArr2.length);
                        parcelObtain.setDataPosition(0);
                        Bundle bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain);
                        parcelObtain.recycle();
                        ActionCallbackBroadcastReceiver.C9046a.m12368b(bundle);
                        this.f31631a = 4;
                        Class<?> cls = Class.forName(strM14635v);
                        if (!InterfaceC8388a.class.isAssignableFrom(cls)) {
                            throw new IllegalStateException("Provided class must implement ActionCallback.");
                        }
                        Object objNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        C19981l.m26523e(objNewInstance, "null cannot be cast to non-null type androidx.glance.appwidget.action.ActionCallback");
                        Object objM10900a = ((InterfaceC8388a) objNewInstance).m10900a();
                        if (objM10900a != enumC18475a) {
                            objM10900a = Unit.f64582a;
                        }
                    } else if (c10122b.m14594E()) {
                        C8128j0 c8128j0 = new C8128j0(asyncRequestWorker.getApplicationContext());
                        this.f31631a = 5;
                    } else if (c10122b.m14595F()) {
                        C10122b.e eVarM14600z = c10122b.m14600z();
                        AbstractC9045a abstractC9045aM12357a4 = C9040a.m12357a(eVarM14600z.m14627x());
                        if (abstractC9045aM12357a4 != null) {
                            Context applicationContext4 = asyncRequestWorker.getApplicationContext();
                            int iM14625u = eVarM14600z.m14625u();
                            AbstractC9094i abstractC9094iM14626v = eVarM14600z.m14626v();
                            int size2 = abstractC9094iM14626v.size();
                            if (size2 == 0) {
                                bArr = C9123z.f31855b;
                            } else {
                                byte[] bArr4 = new byte[size2];
                                abstractC9094iM14626v.mo12527g(size2, bArr4);
                                bArr = bArr4;
                            }
                            Parcel parcelObtain2 = Parcel.obtain();
                            parcelObtain2.unmarshall(bArr, 0, bArr.length);
                            parcelObtain2.setDataPosition(0);
                            Bundle bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2);
                            parcelObtain2.recycle();
                            this.f31631a = 6;
                        }
                    }
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    C8541r.m11034b(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return new AbstractC9554c.a.c();
        }
    }

    public AsyncRequestWorker(Context context, WorkerParameters workerParameters) {
        byte[] bArr;
        Object[] objArr;
        super(context, workerParameters);
        C7858c c7858c = C4087Y.f13770a;
        this.f31629a = C6890q.f23247a;
        C9553b c9553b = workerParameters.f34557b;
        c9553b.getClass();
        Object obj = c9553b.f34584a.get("request");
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
        this.f31630b = C10122b.m14582J(bArr);
    }

    @Override // androidx.work.CoroutineWorker
    public final Object doWork(Continuation<? super AbstractC9554c.a> continuation) {
        return C4054H.m6146e(new C9041b(null), continuation);
    }

    @Override // androidx.work.CoroutineWorker
    public final AbstractC4044C getCoroutineContext() {
        return this.f31629a;
    }
}
