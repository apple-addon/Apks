package androidx.loader.app;

import ae.C8496f;
import ae.C8511u;
import android.os.Bundle;
import android.os.Looper;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p000A.C0002c;
import p108F.C1204c0;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p908v3.AbstractC23638a;
import p908v3.C23639b;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class LoaderManagerImpl extends AbstractC9194a {

    /* JADX INFO: renamed from: a */
    public final Object f32065a;

    /* JADX INFO: renamed from: b */
    public final C9193a f32066b;

    /* JADX INFO: compiled from: MusicApp */
    public static class LoaderInfo<D> extends MutableLiveData<D> implements C23639b.a<D> {
        private final Bundle mArgs;
        private final int mId;
        private InterfaceC9131C mLifecycleOwner;
        private final C23639b<D> mLoader;
        private LoaderObserver<D> mObserver;
        private C23639b<D> mPriorLoader;

        public LoaderInfo(int i10, Bundle bundle, C23639b<D> c23639b, C23639b<D> c23639b2) {
            this.mId = i10;
            this.mArgs = bundle;
            this.mLoader = c23639b;
            this.mPriorLoader = c23639b2;
            if (c23639b.f78974b != null) {
                throw new IllegalStateException("There is already a listener registered");
            }
            c23639b.f78974b = this;
            c23639b.f78973a = i10;
        }

        public C23639b<D> destroy(boolean z10) {
            this.mLoader.m29986a();
            this.mLoader.f78976d = true;
            LoaderObserver<D> loaderObserver = this.mObserver;
            if (loaderObserver != null) {
                removeObserver(loaderObserver);
                if (z10) {
                    loaderObserver.reset();
                }
            }
            C23639b<D> c23639b = this.mLoader;
            LoaderInfo<D> loaderInfo = c23639b.f78974b;
            if (loaderInfo == null) {
                throw new IllegalStateException("No listener register");
            }
            if (loaderInfo != this) {
                throw new IllegalArgumentException("Attempting to unregister the wrong listener");
            }
            c23639b.f78974b = null;
            if ((loaderObserver == null || loaderObserver.hasDeliveredData()) && !z10) {
                return this.mLoader;
            }
            C23639b<D> c23639b2 = this.mLoader;
            c23639b2.f78977e = true;
            c23639b2.f78975c = false;
            c23639b2.f78976d = false;
            c23639b2.f78978f = false;
            return this.mPriorLoader;
        }

        public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.mId);
            printWriter.print(" mArgs=");
            printWriter.println(this.mArgs);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.mLoader);
            C23639b<D> c23639b = this.mLoader;
            String strM10d = C0002c.m10d(str, "  ");
            AbstractC23638a abstractC23638a = (AbstractC23638a) c23639b;
            abstractC23638a.getClass();
            printWriter.print(strM10d);
            printWriter.print("mId=");
            printWriter.print(abstractC23638a.f78973a);
            printWriter.print(" mListener=");
            printWriter.println(abstractC23638a.f78974b);
            if (abstractC23638a.f78975c || abstractC23638a.f78978f) {
                printWriter.print(strM10d);
                printWriter.print("mStarted=");
                printWriter.print(abstractC23638a.f78975c);
                printWriter.print(" mContentChanged=");
                printWriter.print(abstractC23638a.f78978f);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (abstractC23638a.f78976d || abstractC23638a.f78977e) {
                printWriter.print(strM10d);
                printWriter.print("mAbandoned=");
                printWriter.print(abstractC23638a.f78976d);
                printWriter.print(" mReset=");
                printWriter.println(abstractC23638a.f78977e);
            }
            if (abstractC23638a.f78970h != null) {
                printWriter.print(strM10d);
                printWriter.print("mTask=");
                printWriter.print(abstractC23638a.f78970h);
                printWriter.print(" waiting=");
                abstractC23638a.f78970h.getClass();
                printWriter.println(false);
            }
            if (abstractC23638a.f78971i != null) {
                printWriter.print(strM10d);
                printWriter.print("mCancellingTask=");
                printWriter.print(abstractC23638a.f78971i);
                printWriter.print(" waiting=");
                abstractC23638a.f78971i.getClass();
                printWriter.println(false);
            }
            if (this.mObserver != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.mObserver);
                this.mObserver.dump(C0002c.m10d(str, "  "), printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            C23639b<D> loader = getLoader();
            D value = getValue();
            loader.getClass();
            StringBuilder sb2 = new StringBuilder(64);
            if (value == null) {
                sb2.append("null");
            } else {
                Class<?> cls = value.getClass();
                sb2.append(cls.getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(cls)));
                sb2.append("}");
            }
            printWriter.println(sb2.toString());
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(hasActiveObservers());
        }

        public C23639b<D> getLoader() {
            return this.mLoader;
        }

        public boolean isCallbackWaitingForData() {
            LoaderObserver<D> loaderObserver;
            return (!hasActiveObservers() || (loaderObserver = this.mObserver) == null || loaderObserver.hasDeliveredData()) ? false : true;
        }

        public void markForRedelivery() {
            InterfaceC9131C interfaceC9131C = this.mLifecycleOwner;
            LoaderObserver<D> loaderObserver = this.mObserver;
            if (interfaceC9131C == null || loaderObserver == null) {
                return;
            }
            super.removeObserver(loaderObserver);
            observe(interfaceC9131C, loaderObserver);
        }

        @Override // androidx.lifecycle.AbstractC9138H
        public void onActive() {
            C23639b<D> c23639b = this.mLoader;
            c23639b.f78975c = true;
            c23639b.f78977e = false;
            c23639b.f78976d = false;
            C8496f c8496f = (C8496f) c23639b;
            c8496f.f29477j.drainPermits();
            c8496f.m29986a();
            c8496f.f78970h = new AbstractC23638a.a();
            c8496f.m29982b();
        }

        @Override // androidx.lifecycle.AbstractC9138H
        public void onInactive() {
            this.mLoader.f78975c = false;
        }

        @Override // p908v3.C23639b.a
        public void onLoadComplete(C23639b<D> c23639b, D d10) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                setValue(d10);
            } else {
                postValue(d10);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.AbstractC9138H
        public void removeObserver(InterfaceC9141K<? super D> interfaceC9141K) {
            super.removeObserver(interfaceC9141K);
            this.mLifecycleOwner = null;
            this.mObserver = null;
        }

        public C23639b<D> setCallback(InterfaceC9131C interfaceC9131C, AbstractC9194a.a<D> aVar) {
            LoaderObserver<D> loaderObserver = new LoaderObserver<>(this.mLoader, aVar);
            observe(interfaceC9131C, loaderObserver);
            LoaderObserver<D> loaderObserver2 = this.mObserver;
            if (loaderObserver2 != null) {
                removeObserver(loaderObserver2);
            }
            this.mLifecycleOwner = interfaceC9131C;
            this.mObserver = loaderObserver;
            return this.mLoader;
        }

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.AbstractC9138H
        public void setValue(D d10) {
            super.setValue(d10);
            C23639b<D> c23639b = this.mPriorLoader;
            if (c23639b != null) {
                c23639b.f78977e = true;
                c23639b.f78975c = false;
                c23639b.f78976d = false;
                c23639b.f78978f = false;
                this.mPriorLoader = null;
            }
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.mId);
            sb2.append(" : ");
            Class<?> cls = this.mLoader.getClass();
            sb2.append(cls.getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(cls)));
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class LoaderObserver<D> implements InterfaceC9141K<D> {
        private final AbstractC9194a.a<D> mCallback;
        private boolean mDeliveredData = false;
        private final C23639b<D> mLoader;

        public LoaderObserver(C23639b<D> c23639b, AbstractC9194a.a<D> aVar) {
            this.mLoader = c23639b;
            this.mCallback = aVar;
        }

        public void dump(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.mDeliveredData);
        }

        public boolean hasDeliveredData() {
            return this.mDeliveredData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.InterfaceC9141K
        public void onChanged(D d10) {
            this.mDeliveredData = true;
            C8511u c8511u = (C8511u) this.mCallback;
            c8511u.getClass();
            SignInHubActivity signInHubActivity = c8511u.f29486a;
            signInHubActivity.setResult(signInHubActivity.f54171f0, signInHubActivity.f54172g0);
            signInHubActivity.finish();
        }

        public void reset() {
            if (this.mDeliveredData) {
                this.mCallback.getClass();
            }
        }

        public String toString() {
            return this.mCallback.toString();
        }
    }

    /* JADX INFO: renamed from: androidx.loader.app.LoaderManagerImpl$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9193a extends AbstractC9159b0 {

        /* JADX INFO: renamed from: c */
        public static final a f32067c = new a();

        /* JADX INFO: renamed from: a */
        public final C1204c0<LoaderInfo> f32068a = new C1204c0<>();

        /* JADX INFO: renamed from: b */
        public boolean f32069b = false;

        /* JADX INFO: renamed from: androidx.loader.app.LoaderManagerImpl$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a implements C9165e0.c {
            @Override // androidx.lifecycle.C9165e0.c
            /* JADX INFO: renamed from: a */
            public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
                return new C9193a();
            }
        }

        @Override // androidx.lifecycle.AbstractC9159b0
        public final void onCleared() {
            super.onCleared();
            C1204c0<LoaderInfo> c1204c0 = this.f32068a;
            int iM2107h = c1204c0.m2107h();
            for (int i10 = 0; i10 < iM2107h; i10++) {
                c1204c0.m2108i(i10).destroy(true);
            }
            int i11 = c1204c0.f3608d;
            Object[] objArr = c1204c0.f3607c;
            for (int i12 = 0; i12 < i11; i12++) {
                objArr[i12] = null;
            }
            c1204c0.f3608d = 0;
            c1204c0.f3605a = false;
        }
    }

    public LoaderManagerImpl(InterfaceC9131C interfaceC9131C, C9167f0 store) {
        this.f32065a = interfaceC9131C;
        C9193a.a aVar = C9193a.f32067c;
        C19981l.m26525g(store, "store");
        AbstractC23015a.a defaultCreationExtras = AbstractC23015a.a.f76903b;
        C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
        C23411d c23411d = new C23411d(store, aVar, defaultCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(C9193a.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f32066b = (C9193a) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public final void m12828b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C1204c0<LoaderInfo> c1204c0 = this.f32066b.f32068a;
        if (c1204c0.m2107h() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            for (int i10 = 0; i10 < c1204c0.m2107h(); i10++) {
                LoaderInfo loaderInfoM2108i = c1204c0.m2108i(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(c1204c0.m2105f(i10));
                printWriter.print(": ");
                printWriter.println(loaderInfoM2108i.toString());
                loaderInfoM2108i.dump(str2, fileDescriptor, printWriter, strArr);
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Class<?> cls = this.f32065a.getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append("}}");
        return sb2.toString();
    }
}
