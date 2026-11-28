package androidx.loader.app;

import A.c;
import F.c0;
import android.os.Bundle;
import android.os.Looper;
import androidx.lifecycle.C;
import androidx.lifecycle.K;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.jvm.internal.l;
import p016ae.f;
import p016ae.u;
import p413u3.d;
import p431v3.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class LoaderManagerImpl extends androidx.loader.app.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f31601b;

    /* JADX INFO: compiled from: MusicApp */
    public static class LoaderInfo<D> extends MutableLiveData<D> implements b.a<D> {
        private final Bundle mArgs;
        private final int mId;
        private C mLifecycleOwner;
        private final b<D> mLoader;
        private LoaderObserver<D> mObserver;
        private b<D> mPriorLoader;

        public LoaderInfo(int i10, Bundle bundle, b<D> bVar, b<D> bVar2) {
            this.mId = i10;
            this.mArgs = bundle;
            this.mLoader = bVar;
            this.mPriorLoader = bVar2;
            if (bVar.f77218b != null) {
                throw new IllegalStateException("There is already a listener registered");
            }
            bVar.f77218b = this;
            bVar.f77217a = i10;
        }

        public b<D> destroy(boolean z10) {
            this.mLoader.a();
            this.mLoader.f77220d = true;
            LoaderObserver<D> loaderObserver = this.mObserver;
            if (loaderObserver != null) {
                removeObserver(loaderObserver);
                if (z10) {
                    loaderObserver.reset();
                }
            }
            b<D> bVar = this.mLoader;
            LoaderInfo<D> loaderInfo = bVar.f77218b;
            if (loaderInfo == null) {
                throw new IllegalStateException("No listener register");
            }
            if (loaderInfo != this) {
                throw new IllegalArgumentException("Attempting to unregister the wrong listener");
            }
            bVar.f77218b = null;
            if ((loaderObserver == null || loaderObserver.hasDeliveredData()) && !z10) {
                return this.mLoader;
            }
            b<D> bVar2 = this.mLoader;
            bVar2.f77221e = true;
            bVar2.f77219c = false;
            bVar2.f77220d = false;
            bVar2.f77222f = false;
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
            b<D> bVar = this.mLoader;
            String strD = c.d(str, "  ");
            p431v3.a aVar = (p431v3.a) bVar;
            aVar.getClass();
            printWriter.print(strD);
            printWriter.print("mId=");
            printWriter.print(aVar.f77217a);
            printWriter.print(" mListener=");
            printWriter.println(aVar.f77218b);
            if (aVar.f77219c || aVar.f77222f) {
                printWriter.print(strD);
                printWriter.print("mStarted=");
                printWriter.print(aVar.f77219c);
                printWriter.print(" mContentChanged=");
                printWriter.print(aVar.f77222f);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (aVar.f77220d || aVar.f77221e) {
                printWriter.print(strD);
                printWriter.print("mAbandoned=");
                printWriter.print(aVar.f77220d);
                printWriter.print(" mReset=");
                printWriter.println(aVar.f77221e);
            }
            if (aVar.f77214h != null) {
                printWriter.print(strD);
                printWriter.print("mTask=");
                printWriter.print(aVar.f77214h);
                printWriter.print(" waiting=");
                aVar.f77214h.getClass();
                printWriter.println(false);
            }
            if (aVar.f77215i != null) {
                printWriter.print(strD);
                printWriter.print("mCancellingTask=");
                printWriter.print(aVar.f77215i);
                printWriter.print(" waiting=");
                aVar.f77215i.getClass();
                printWriter.println(false);
            }
            if (this.mObserver != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.mObserver);
                this.mObserver.dump(c.d(str, "  "), printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            b<D> loader = getLoader();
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

        public b<D> getLoader() {
            return this.mLoader;
        }

        public boolean isCallbackWaitingForData() {
            LoaderObserver<D> loaderObserver;
            return (!hasActiveObservers() || (loaderObserver = this.mObserver) == null || loaderObserver.hasDeliveredData()) ? false : true;
        }

        public void markForRedelivery() {
            C c10 = this.mLifecycleOwner;
            LoaderObserver<D> loaderObserver = this.mObserver;
            if (c10 == null || loaderObserver == null) {
                return;
            }
            super.removeObserver(loaderObserver);
            observe(c10, loaderObserver);
        }

        @Override // androidx.lifecycle.H
        public void onActive() {
            b<D> bVar = this.mLoader;
            bVar.f77219c = true;
            bVar.f77221e = false;
            bVar.f77220d = false;
            f fVar = (f) bVar;
            fVar.f29063j.drainPermits();
            fVar.a();
            fVar.f77214h = new p431v3.a.RunnableC0848a();
            fVar.b();
        }

        @Override // androidx.lifecycle.H
        public void onInactive() {
            this.mLoader.f77219c = false;
        }

        @Override // v3.b.a
        public void onLoadComplete(b<D> bVar, D d10) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                setValue(d10);
            } else {
                postValue(d10);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.H
        public void removeObserver(K<? super D> k10) {
            super.removeObserver(k10);
            this.mLifecycleOwner = null;
            this.mObserver = null;
        }

        public b<D> setCallback(C c10, androidx.loader.app.a.InterfaceC0370a<D> interfaceC0370a) {
            LoaderObserver<D> loaderObserver = new LoaderObserver<>(this.mLoader, interfaceC0370a);
            observe(c10, loaderObserver);
            LoaderObserver<D> loaderObserver2 = this.mObserver;
            if (loaderObserver2 != null) {
                removeObserver(loaderObserver2);
            }
            this.mLifecycleOwner = c10;
            this.mObserver = loaderObserver;
            return this.mLoader;
        }

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.H
        public void setValue(D d10) {
            super.setValue(d10);
            b<D> bVar = this.mPriorLoader;
            if (bVar != null) {
                bVar.f77221e = true;
                bVar.f77219c = false;
                bVar.f77220d = false;
                bVar.f77222f = false;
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
    public static class LoaderObserver<D> implements K<D> {
        private final androidx.loader.app.a.InterfaceC0370a<D> mCallback;
        private boolean mDeliveredData = false;
        private final b<D> mLoader;

        public LoaderObserver(b<D> bVar, androidx.loader.app.a.InterfaceC0370a<D> interfaceC0370a) {
            this.mLoader = bVar;
            this.mCallback = interfaceC0370a;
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
        @Override // androidx.lifecycle.K
        public void onChanged(D d10) {
            this.mDeliveredData = true;
            u uVar = (u) this.mCallback;
            uVar.getClass();
            SignInHubActivity signInHubActivity = uVar.f29072a;
            signInHubActivity.setResult(signInHubActivity.f52739f0, signInHubActivity.f52740g0);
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

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends b0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0369a f31602c = new C0369a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c0<LoaderInfo> f31603a = new c0<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f31604b = false;

        /* JADX INFO: renamed from: androidx.loader.app.LoaderManagerImpl$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0369a implements e0.c {
            @Override // androidx.lifecycle.e0.c
            public final <T extends b0> T a(Class<T> cls) {
                return new a();
            }
        }

        @Override // androidx.lifecycle.b0
        public final void onCleared() {
            super.onCleared();
            c0<LoaderInfo> c0Var = this.f31603a;
            int iH = c0Var.h();
            for (int i10 = 0; i10 < iH; i10++) {
                c0Var.i(i10).destroy(true);
            }
            int i11 = c0Var.f3598d;
            Object[] objArr = c0Var.f3597c;
            for (int i12 = 0; i12 < i11; i12++) {
                objArr[i12] = null;
            }
            c0Var.f3598d = 0;
            c0Var.f3595a = false;
        }
    }

    public LoaderManagerImpl(C c10, f0 store) {
        this.f31600a = c10;
        a.C0369a c0369a = a.f31602c;
        l.g(store, "store");
        p374s3.a.C0822a defaultCreationExtras = p374s3.a.C0822a.f75177b;
        l.g(defaultCreationExtras, "defaultCreationExtras");
        d dVar = new d(store, c0369a, defaultCreationExtras);
        p445vi.d dVarK = p287ni.a.k(a.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f31601b = (a) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
    }

    @Deprecated
    public final void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        c0<LoaderInfo> c0Var = this.f31601b.f31603a;
        if (c0Var.h() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            for (int i10 = 0; i10 < c0Var.h(); i10++) {
                LoaderInfo loaderInfoI = c0Var.i(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(c0Var.f(i10));
                printWriter.print(": ");
                printWriter.println(loaderInfoI.toString());
                loaderInfoI.dump(str2, fileDescriptor, printWriter, strArr);
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Class<?> cls = this.f31600a.getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append("}}");
        return sb2.toString();
    }
}
