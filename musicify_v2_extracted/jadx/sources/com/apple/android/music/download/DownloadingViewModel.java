package com.apple.android.music.download;

import F9.o;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.w0;
import com.apple.android.music.download.controller.DownloadService;
import com.apple.android.music.download.e.a;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.viewmodel.DisposableEventObservable;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadingViewModel extends AndroidViewModel implements p398t8.c {
    private static final String TAG = "DownloadingViewModel";
    private w0 dataSource;
    public MutableLiveData<w0> dataSourceMutableLiveData;
    public DisposableEventObservable<Boolean> goBack;
    boolean isBackActionPending;
    private Ah.b queryDownloadingItems;
    public MutableLiveData<Boolean> showLoader;
    private l svQueryResults;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43001a;

        static {
            int[] iArr = new int[p398t8.d.values().length];
            f43001a = iArr;
            try {
                iArr[p398t8.d.COMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43001a[p398t8.d.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43001a[p398t8.d.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43001a[p398t8.d.SERVICE_COMPLETE_ALL_UI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f43001a[p398t8.d.SERVICE_COMPLETE_ALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f43001a[p398t8.d.SERVICE_CANCEL_ALL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f43001a[p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE.ordinal()] = 7;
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

    private w0 cloneDataSource() {
        w0 w0Var = (w0) this.dataSource.m17clone();
        this.dataSource = w0Var;
        return w0Var;
    }

    private Context getContext() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.a();
    }

    public synchronized void finish() {
        if (this.isBackActionPending) {
            return;
        }
        this.isBackActionPending = true;
        this.goBack.postValue(Boolean.TRUE);
    }

    @Override // p398t8.c
    public String getIdForDownloadProgress() {
        return null;
    }

    public void loadDownloadingData() {
        DownloadService downloadService;
        this.showLoader.postValue(Boolean.TRUE);
        if (!o.t()) {
            finish();
            return;
        }
        DownloadService.d dVar = com.apple.android.music.download.controller.a.f43027c;
        ArrayList arrayListB = null;
        if (dVar != null && (downloadService = dVar.f43022f.get()) != null) {
            arrayListB = downloadService.f43008c.f3273f.b();
        }
        Objects.toString(arrayListB);
        this.showLoader.postValue(Boolean.FALSE);
        if (arrayListB == null) {
            finish();
            return;
        }
        Context context = getContext();
        e eVar = new e();
        d dVar2 = new d();
        dVar2.f43041c = context;
        dVar2.f43042d = new c(dVar2);
        eVar.f43043c = dVar2;
        eVar.f43044d = eVar.new a(arrayListB);
        this.dataSource = eVar;
        this.dataSourceMutableLiveData.postValue(eVar);
        tryRegisterDownloadListener();
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        com.apple.android.music.download.controller.a.u(this);
        l lVar = this.svQueryResults;
        if (lVar != null) {
            lVar.release();
        }
        Ah.b bVar = this.queryDownloadingItems;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // p398t8.c
    public void onDownloadStateChanged(p398t8.b bVar, p398t8.d dVar) {
        int iN;
        if (this.dataSource == null) {
            return;
        }
        if (bVar == null) {
            int i10 = a.f43001a[dVar.ordinal()];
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
        bVar.getId();
        Objects.toString(dVar);
        int i11 = a.f43001a[dVar.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            synchronized (this) {
                try {
                    cloneDataSource();
                    e eVar = (e) this.dataSource;
                    long j10 = bVar.f76163c;
                    synchronized (eVar) {
                        iN = eVar.f43044d.n(j10);
                    }
                    bVar.getId();
                    dVar.toString();
                    if (iN > 0) {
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
                BaseContentItem baseContentItemN = ((e) this.dataSource).n(i10, j10);
                if (baseContentItemN != null) {
                    com.apple.android.music.download.controller.a.b(baseContentItemN);
                    this.dataSourceMutableLiveData.postValue(this.dataSource);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p398t8.c
    public boolean shouldReceiveDownloadProgress() {
        return false;
    }

    public void tryRegisterDownloadListener() {
        w0 w0Var = this.dataSource;
        if (w0Var == null || w0Var.getItemCount() <= 1) {
            return;
        }
        com.apple.android.music.download.controller.a.q(this);
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
    }

    @Override // p398t8.c
    public void onDownloadProgressChanged(float f10) {
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onDownloadEventData(p398t8.b bVar, Object obj) {
    }
}
