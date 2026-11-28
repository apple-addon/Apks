package com.apple.android.music.download;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.download.C12359e.a;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.viewmodel.DisposableEventObservable;
import java.util.ArrayList;
import java.util.Objects;
import p017Ah.InterfaceC0136b;
import p118F9.C1369o;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadingViewModel extends AndroidViewModel implements InterfaceC23302c {
    private static final String TAG = "DownloadingViewModel";
    private C12174w0 dataSource;
    public MutableLiveData<C12174w0> dataSourceMutableLiveData;
    public DisposableEventObservable<Boolean> goBack;
    boolean isBackActionPending;
    private InterfaceC0136b queryDownloadingItems;
    public MutableLiveData<Boolean> showLoader;
    private AbstractC10525l svQueryResults;

    /* JADX INFO: renamed from: com.apple.android.music.download.DownloadingViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C12347a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44211a;

        static {
            int[] iArr = new int[EnumC23303d.values().length];
            f44211a = iArr;
            try {
                iArr[EnumC23303d.COMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44211a[EnumC23303d.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44211a[EnumC23303d.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44211a[EnumC23303d.SERVICE_COMPLETE_ALL_UI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44211a[EnumC23303d.SERVICE_COMPLETE_ALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44211a[EnumC23303d.SERVICE_CANCEL_ALL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44211a[EnumC23303d.SERVICE_DOWNLOAD_NUMBER_UPDATE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public DownloadingViewModel(Application application) {
        super(application);
        this.isBackActionPending = false;
        this.showLoader = new MutableLiveData<>();
        this.dataSourceMutableLiveData = new MutableLiveData<>();
        this.goBack = new DisposableEventObservable<>();
    }

    private C12174w0 cloneDataSource() {
        C12174w0 c12174w0 = (C12174w0) this.dataSource.m32322clone();
        this.dataSource = c12174w0;
        return c12174w0;
    }

    private Context getContext() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15193a();
    }

    public synchronized void finish() {
        if (this.isBackActionPending) {
            return;
        }
        this.isBackActionPending = true;
        this.goBack.postValue(Boolean.TRUE);
    }

    @Override // p881t8.InterfaceC23302c
    public String getIdForDownloadProgress() {
        return null;
    }

    public void loadDownloadingData() {
        DownloadService downloadService;
        this.showLoader.postValue(Boolean.TRUE);
        if (!C1369o.m2323t()) {
            finish();
            return;
        }
        DownloadService.BinderC12354d binderC12354d = C12357a.f44238c;
        ArrayList arrayListM2683b = null;
        if (binderC12354d != null && (downloadService = binderC12354d.f44233f.get()) != null) {
            arrayListM2683b = downloadService.f44218c.f3278f.m2683b();
        }
        Objects.toString(arrayListM2683b);
        this.showLoader.postValue(Boolean.FALSE);
        if (arrayListM2683b == null) {
            finish();
            return;
        }
        Context context = getContext();
        C12359e c12359e = new C12359e();
        C12358d c12358d = new C12358d();
        c12358d.f44252c = context;
        c12358d.f44253d = new C12350c(c12358d);
        c12359e.f44254c = c12358d;
        c12359e.f44255d = c12359e.new a(arrayListM2683b);
        this.dataSource = c12359e;
        this.dataSourceMutableLiveData.postValue(c12359e);
        tryRegisterDownloadListener();
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        C12357a.m16325u(this);
        AbstractC10525l abstractC10525l = this.svQueryResults;
        if (abstractC10525l != null) {
            abstractC10525l.release();
        }
        InterfaceC0136b interfaceC0136b = this.queryDownloadingItems;
        if (interfaceC0136b != null) {
            interfaceC0136b.dispose();
        }
    }

    @Override // p881t8.InterfaceC23302c
    public void onDownloadStateChanged(C23301b c23301b, EnumC23303d enumC23303d) {
        int iM16327n;
        if (this.dataSource == null) {
            return;
        }
        if (c23301b == null) {
            int i10 = C12347a.f44211a[enumC23303d.ordinal()];
            if (i10 == 4 || i10 == 5 || i10 == 6) {
                finish();
                return;
            } else {
                if (i10 != 7) {
                    return;
                }
                synchronized (this) {
                    cloneDataSource();
                    this.dataSourceMutableLiveData.postValue(this.dataSource);
                }
                return;
            }
        }
        c23301b.getId();
        Objects.toString(enumC23303d);
        int i11 = C12347a.f44211a[enumC23303d.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            synchronized (this) {
                try {
                    cloneDataSource();
                    C12359e c12359e = (C12359e) this.dataSource;
                    long j10 = c23301b.f77908c;
                    synchronized (c12359e) {
                        iM16327n = c12359e.f44255d.m16327n(j10);
                    }
                    c23301b.getId();
                    enumC23303d.toString();
                    if (iM16327n > 0) {
                        this.dataSourceMutableLiveData.postValue(this.dataSource);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void onSwiped(int i10, long j10) {
        synchronized (this) {
            try {
                cloneDataSource();
                BaseContentItem baseContentItemM16326n = ((C12359e) this.dataSource).m16326n(i10, j10);
                if (baseContentItemM16326n != null) {
                    C12357a.m16306b(baseContentItemM16326n);
                    this.dataSourceMutableLiveData.postValue(this.dataSource);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p881t8.InterfaceC23302c
    public boolean shouldReceiveDownloadProgress() {
        return false;
    }

    public void tryRegisterDownloadListener() {
        C12174w0 c12174w0 = this.dataSource;
        if (c12174w0 == null || c12174w0.getItemCount() <= 1) {
            return;
        }
        C12357a.m16321q(this);
    }

    @Override // p881t8.InterfaceC23302c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
    }

    @Override // p881t8.InterfaceC23302c
    public void onDownloadProgressChanged(float f10) {
    }

    @Override // p881t8.InterfaceC23302c
    public /* bridge */ /* synthetic */ void onDownloadEventData(C23301b c23301b, Object obj) {
    }
}
