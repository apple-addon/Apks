package com.apple.android.music.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadedEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonDownloadingEvent;
import com.apple.android.music.common.event.AddDownloadStateButtonLoadingEvent;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.medialibrary.actions.AddToLibraryMLAction;
import com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ItemWrapper;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p017Ah.C0135a;
import p017Ah.InterfaceC0136b;
import p083Dh.InterfaceC0870b;
import p097E9.C1040b;
import p1000zh.InterfaceC25925k;
import p118F9.C1369o;
import p126Fh.C1434a;
import p195J3.C2444A;
import p196J4.C2729k0;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p313Oj.AbstractC4538e;
import p324P9.C4592d;
import p324P9.C4594f;
import p324P9.C4596h;
import p363R6.C5033b;
import p436Uj.C6877d;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p753lh.C20390b;
import p803oi.InterfaceC21233l;
import p829q8.InterfaceC22696w0;
import p881t8.C23301b;
import p881t8.C23304e;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.common.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11598a extends FrameLayout {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f41912k = 0;

    /* JADX INFO: renamed from: a */
    public BaseContentItem f41913a;

    /* JADX INFO: renamed from: b */
    public ViewDataBinding f41914b;

    /* JADX INFO: renamed from: c */
    public int f41915c;

    /* JADX INFO: renamed from: d */
    public c f41916d;

    /* JADX INFO: renamed from: e */
    public InterfaceC22696w0 f41917e;

    /* JADX INFO: renamed from: f */
    public boolean f41918f;

    /* JADX INFO: renamed from: g */
    public final WeakReference<C23304e> f41919g;

    /* JADX INFO: renamed from: h */
    public C0135a f41920h;

    /* JADX INFO: renamed from: j */
    public C4059J0 f41921j;

    /* JADX INFO: renamed from: com.apple.android.music.common.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC21233l<C4592d, Unit> {
        public a() {
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(C4592d c4592d) {
            Object obj = c4592d.f15520b;
            boolean z10 = obj instanceof AddToLibrarySuccessMLEvent;
            AbstractC11598a abstractC11598a = AbstractC11598a.this;
            if (z10) {
                int i10 = AbstractC11598a.f41912k;
                if (abstractC11598a.m15884g((AddToLibrarySuccessMLEvent) obj)) {
                    abstractC11598a.f41913a.setLoading(false);
                    abstractC11598a.f41913a.setInLibrary(true);
                    C1369o.m2327x(abstractC11598a.f41913a).m32294i(C25431a.m31570a()).m32295j(new C2729k0(abstractC11598a, 1), C1434a.f4452e);
                }
            } else if (obj instanceof AddToLibraryFailedMLEvent) {
                int i11 = AbstractC11598a.f41912k;
                if (abstractC11598a.m15884g((AddToLibraryFailedMLEvent) obj)) {
                    abstractC11598a.f41913a.setLoading(false);
                    abstractC11598a.setState(0);
                }
            } else if (obj instanceof RemoveOfflineAvailableSuccessMLEvent) {
                RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent = (RemoveOfflineAvailableSuccessMLEvent) obj;
                int i12 = AbstractC11598a.f41912k;
                if (abstractC11598a.m15884g(removeOfflineAvailableSuccessMLEvent) || abstractC11598a.m15883f(removeOfflineAvailableSuccessMLEvent)) {
                    abstractC11598a.f41913a.setDownloaded(false);
                    abstractC11598a.f41913a.setDownloading(false);
                    abstractC11598a.f41913a.setLoading(false);
                    abstractC11598a.setState(1);
                }
            } else if (obj instanceof RemoveFromLibraryFailedMLEvent) {
                RemoveFromLibraryFailedMLEvent removeFromLibraryFailedMLEvent = (RemoveFromLibraryFailedMLEvent) obj;
                int i13 = AbstractC11598a.f41912k;
                if (abstractC11598a.m15884g(removeFromLibraryFailedMLEvent) || abstractC11598a.m15883f(removeFromLibraryFailedMLEvent)) {
                    abstractC11598a.f41913a.setLoading(false);
                    abstractC11598a.setState(1);
                }
            } else if (obj instanceof RemoveFromLibrarySuccessMLEvent) {
                RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent = (RemoveFromLibrarySuccessMLEvent) obj;
                int i14 = AbstractC11598a.f41912k;
                if (abstractC11598a.m15884g(removeFromLibrarySuccessMLEvent) || abstractC11598a.m15883f(removeFromLibrarySuccessMLEvent)) {
                    abstractC11598a.f41913a.setInLibrary(false);
                    abstractC11598a.f41913a.setLoading(false);
                    abstractC11598a.f41913a.setPersistentId(0L);
                    abstractC11598a.setState(0);
                }
            } else if (obj instanceof RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent) {
                RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent removeFromLibraryStartMLEvent = (RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent) obj;
                int i15 = AbstractC11598a.f41912k;
                if (abstractC11598a.m15884g(removeFromLibraryStartMLEvent) || abstractC11598a.m15883f(removeFromLibraryStartMLEvent)) {
                    abstractC11598a.setState(6);
                }
            } else if (obj instanceof AddToLibraryMLAction.AddToLibraryStartMLEvent) {
                int i16 = AbstractC11598a.f41912k;
                if (abstractC11598a.m15884g((AddToLibraryMLAction.AddToLibraryStartMLEvent) obj)) {
                    abstractC11598a.setState(6);
                }
            } else if (obj instanceof RemoveOfflineAvailableMLAction.C13328a) {
                RemoveOfflineAvailableMLAction.C13328a c13328a = (RemoveOfflineAvailableMLAction.C13328a) obj;
                int i17 = AbstractC11598a.f41912k;
                if (abstractC11598a.m15884g(c13328a) || abstractC11598a.m15883f(c13328a)) {
                    abstractC11598a.setState(4);
                }
            } else if (obj instanceof RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) {
                RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent removeOfflineAvailableFailedMLEvent = (RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) obj;
                int i18 = AbstractC11598a.f41912k;
                if (abstractC11598a.m15884g(removeOfflineAvailableFailedMLEvent) || abstractC11598a.m15883f(removeOfflineAvailableFailedMLEvent)) {
                    abstractC11598a.setState(3);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements InterfaceC25925k<MediaLibrary.MediaLibraryState> {
        public b() {
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            AbstractC11598a.this.f41920h.mo316c(interfaceC0136b);
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            int i10 = AbstractC11598a.f41912k;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(MediaLibrary.MediaLibraryState mediaLibraryState) {
            if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED) {
                AbstractC11598a.this.setEnableButton(true);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            int i10 = AbstractC11598a.f41912k;
            th2.toString();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements InterfaceC23302c {
        public c() {
        }

        @Override // p881t8.InterfaceC23302c
        public final String getIdForDownloadProgress() {
            return Long.valueOf(AbstractC11598a.this.f41913a.getPersistentId()).toString();
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadProgressChanged(float f10) {
            AbstractC11598a abstractC11598a = AbstractC11598a.this;
            BaseContentItem baseContentItem = abstractC11598a.f41913a;
            if (baseContentItem != null) {
                baseContentItem.setProgress(f10);
                abstractC11598a.f41914b.mo11688j0(C13449BR.progress, Float.valueOf(f10));
                abstractC11598a.f41914b.m11694n();
            }
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d enumC23303d) {
            if (enumC23303d == EnumC23303d.SERVICE_DOWNLOAD_NUMBER_UPDATE) {
                return;
            }
            AbstractC11598a abstractC11598a = AbstractC11598a.this;
            if (c23301b == null) {
                BaseContentItem baseContentItem = abstractC11598a.f41913a;
                if (baseContentItem != null && c23301b == null && (enumC23303d == EnumC23303d.SERVICE_CANCEL_ALL || enumC23303d == EnumC23303d.SERVICE_COMPLETE_ALL || enumC23303d == EnumC23303d.SERVICE_OUT_OF_STORAGE)) {
                    baseContentItem.setLoading(false);
                    abstractC11598a.f41913a.setDownloading(false);
                    abstractC11598a.m15885h(abstractC11598a.f41913a);
                    abstractC11598a.m15882b(abstractC11598a.f41913a);
                    return;
                }
                if (baseContentItem == null || enumC23303d != EnumC23303d.SERVICE_PAUSED) {
                    return;
                }
                int i10 = AbstractC11598a.f41912k;
                baseContentItem.getTitle();
                abstractC11598a.f41913a.getPersistentId();
                abstractC11598a.m15882b(abstractC11598a.f41913a);
                return;
            }
            int i11 = AbstractC11598a.f41912k;
            c23301b.getId();
            abstractC11598a.f41913a.getPersistentId();
            Objects.toString(enumC23303d);
            if (abstractC11598a.f41913a.getPersistentId() == c23301b.f77908c) {
                EnumC23303d enumC23303d2 = EnumC23303d.CANCEL;
                if (enumC23303d == enumC23303d2) {
                    abstractC11598a.f41913a.setLoading(false);
                    abstractC11598a.f41913a.setDownloading(false);
                    abstractC11598a.m15885h(abstractC11598a.f41913a);
                    abstractC11598a.m15882b(abstractC11598a.f41913a);
                    return;
                }
                if (enumC23303d == enumC23303d2) {
                    abstractC11598a.setState(1);
                    return;
                }
                if (enumC23303d == EnumC23303d.COMPLETE) {
                    abstractC11598a.f41913a.setLoading(false);
                    abstractC11598a.f41913a.setDownloaded(true);
                    abstractC11598a.f41913a.setDownloading(false);
                    abstractC11598a.m15882b(abstractC11598a.f41913a);
                    return;
                }
                if (enumC23303d == EnumC23303d.START || enumC23303d == EnumC23303d.IDLE) {
                    abstractC11598a.setState(2);
                    return;
                }
                if (enumC23303d == EnumC23303d.REQUEST_RECEIVED) {
                    abstractC11598a.mo15836d();
                } else if (enumC23303d == EnumC23303d.ERROR) {
                    abstractC11598a.f41913a.setLoading(false);
                    abstractC11598a.f41913a.setDownloading(false);
                    abstractC11598a.m15882b(abstractC11598a.f41913a);
                }
            }
        }

        @Override // p881t8.InterfaceC23302c
        public final boolean shouldReceiveDownloadProgress() {
            BaseContentItem baseContentItem = AbstractC11598a.this.f41913a;
            return baseContentItem != null && baseContentItem.getPersistentId() > 0;
        }
    }

    public AbstractC11598a(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: renamed from: a */
    public static void m15881a(AbstractC11598a abstractC11598a, CollectionItemView collectionItemView, InterfaceC22696w0 interfaceC22696w0, InterfaceC11571R0 interfaceC11571R0, boolean z10, boolean z11, boolean z12, int i10, boolean z13, boolean z14, boolean z15) {
        abstractC11598a.setBindingComponent(interfaceC22696w0);
        abstractC11598a.setCollectionItemView(collectionItemView);
        abstractC11598a.setController(interfaceC11571R0);
        abstractC11598a.setIsEditMode(z10);
        abstractC11598a.setAddMusicToPlaylistMode(z11);
        abstractC11598a.setIsItemSelected(z12);
        abstractC11598a.setPosition(i10);
        abstractC11598a.setIsShowOffYourPlaylistMode(z13);
        abstractC11598a.setSwipingActionSupported(z14);
        abstractC11598a.setAvailable(z15);
    }

    private InterfaceC25925k<MediaLibrary.MediaLibraryState> getLibraryStateObserver() {
        return new b();
    }

    private void setActionEnabled(int i10) {
        this.f41914b.mo11688j0(C13449BR.isActionDisabled, Boolean.valueOf(i10 == 6));
    }

    private void setAddMusicToPlaylistMode(boolean z10) {
        this.f41914b.mo11688j0(13, Boolean.valueOf(z10));
    }

    private void setBindingComponent(InterfaceC22696w0 interfaceC22696w0) {
        if (interfaceC22696w0 == null || this.f41917e != null) {
            return;
        }
        this.f41917e = interfaceC22696w0;
        this.f41914b = C8878g.m11715d(LayoutInflater.from(getContext()), getBindingLayoutId(), this, true, interfaceC22696w0);
    }

    private void setCollectionItemView(CollectionItemView collectionItemView) {
        if (this.f41914b == null) {
            this.f41914b = C8878g.m11715d(LayoutInflater.from(getContext()), getBindingLayoutId(), this, true, C8878g.f31039b);
        }
        if (collectionItemView instanceof ItemWrapper) {
            ItemWrapper itemWrapper = (ItemWrapper) collectionItemView;
            if (itemWrapper.getSourceItem() instanceof BaseContentItem) {
                this.f41913a = (BaseContentItem) itemWrapper.getSourceItem();
            } else {
                CollectionItemView sourceItem = itemWrapper.getSourceItem();
                if (sourceItem instanceof PageModule) {
                    PageModule pageModule = (PageModule) sourceItem;
                    C5033b.m7337m(CarrierLinkQueryParameters.ADAM_ID, "itemWrapper.getSourceItem() instance of PageModule " + collectionItemView.getUrl() + " / " + collectionItemView.getContentType());
                    if (pageModule.getContentItems() != null && pageModule.getContentItems().size() > 0) {
                        this.f41913a = (BaseContentItem) pageModule.getContentItems().get(0);
                    }
                }
            }
        } else if (collectionItemView instanceof BaseContentItem) {
            this.f41913a = (BaseContentItem) collectionItemView;
        }
        BaseContentItem baseContentItem = this.f41913a;
        if (baseContentItem != null) {
            if (baseContentItem.getContentType() == 6) {
                this.f41914b.mo11688j0(C13449BR.isTrackActionVisible, Boolean.FALSE);
            } else if (this.f41913a.isDownloaded()) {
                this.f41914b.mo11688j0(C13449BR.isTrackActionVisible, Boolean.TRUE);
            }
            m15885h(this.f41913a);
            m15882b(this.f41913a);
        }
    }

    private void setController(InterfaceC11571R0 interfaceC11571R0) {
        this.f41914b.mo11688j0(95, interfaceC11571R0);
    }

    private void setIsEditMode(boolean z10) {
        this.f41914b.mo11688j0(219, Boolean.valueOf(z10));
    }

    private void setPosition(int i10) {
        this.f41914b.mo11688j0(336, Integer.valueOf(i10));
    }

    private void setProgress(float f10) {
        this.f41914b.mo11688j0(C13449BR.progress, Float.valueOf(f10));
    }

    /* JADX INFO: renamed from: b */
    public final void m15882b(BaseContentItem baseContentItem) {
        if (C12357a.m16310f() == null) {
            baseContentItem.setDownloading(false);
        }
        WeakReference<C23304e> weakReference = this.f41919g;
        if (weakReference.get() != null && weakReference.get().m29609c(Long.toString(baseContentItem.getPersistentId()))) {
            baseContentItem.setDownloaded(true);
            baseContentItem.setDownloading(false);
        }
        if (weakReference.get() != null) {
            C23304e c23304e = weakReference.get();
            String id2 = Long.toString(baseContentItem.getPersistentId());
            c23304e.getClass();
            C19981l.m26525g(id2, "id");
            EnumC23303d enumC23303d = c23304e.f77911a.get(id2);
            if (enumC23303d != null && (enumC23303d == EnumC23303d.ERROR || enumC23303d == EnumC23303d.CANCEL)) {
                baseContentItem.setDownloaded(false);
                baseContentItem.setDownloading(false);
            }
        }
        if (weakReference.get() != null && weakReference.get().m29608b(Long.toString(baseContentItem.getPersistentId()))) {
            baseContentItem.setDownloading(true);
        }
        if (baseContentItem.isDownloaded()) {
            if (baseContentItem.isInLibrary()) {
                setState(3);
            } else {
                setState(0);
            }
        } else if (baseContentItem.isDownloading()) {
            setState(2);
            float fM16311g = C12357a.m16311g(Long.toString(baseContentItem.getPersistentId()));
            if (fM16311g > 0.0f) {
                baseContentItem.setLoading(false);
            }
            baseContentItem.setProgress(fM16311g);
            setProgress(fM16311g);
        } else if (baseContentItem.isInLibrary()) {
            setState(1);
        } else {
            setState(0);
        }
        if (baseContentItem.isLoading()) {
            setState(4);
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo15836d() {
        setState(2);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m15883f(C1040b c1040b) {
        BaseContentItem baseContentItem = this.f41913a;
        return (baseContentItem == null || baseContentItem.getCollectionPersistentId() == 0 || c1040b.f3294b != this.f41913a.getCollectionPersistentId()) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m15884g(C1040b c1040b) {
        BaseContentItem baseContentItem = this.f41913a;
        if (baseContentItem == null) {
            return false;
        }
        long j10 = c1040b.f3294b;
        if (j10 != 0 && j10 == baseContentItem.getPersistentId()) {
            return true;
        }
        String str = c1040b.f3293a;
        return str != null && str.equals(this.f41913a.getId());
    }

    public ViewDataBinding getBinding() {
        return this.f41914b;
    }

    public abstract int getBindingLayoutId();

    public InterfaceC23302c getProgressListener() {
        if (this.f41916d == null) {
            this.f41916d = new c();
        }
        return this.f41916d;
    }

    /* JADX INFO: renamed from: h */
    public final void m15885h(BaseContentItem baseContentItem) {
        baseContentItem.setProgress(-1.0f);
        setProgress(-1.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C7858c c7858c = C4087Y.f13770a;
        AbstractC4538e dispatcher = C6890q.f23247a;
        C19981l.m26525g(dispatcher, "dispatcher");
        C6877d c6877dM6142a = C4054H.m6142a(dispatcher);
        a aVar = new a();
        C4594f c4594f = C4594f.f15522a;
        this.f41921j = C4101g.m6221c(c6877dM6142a, null, null, new C4596h(aVar, null), 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C4059J0 c4059j0 = this.f41921j;
        if (c4059j0 == null || !c4059j0.isActive()) {
            return;
        }
        this.f41921j.mo6132a(null);
    }

    public void onEventMainThread(AddDownloadStateButtonLoadingEvent addDownloadStateButtonLoadingEvent) {
        if (m15884g(addDownloadStateButtonLoadingEvent)) {
            setState(4);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        if (i10 == 0) {
            if (!C20390b.m26863b().m26866e(this)) {
                C20390b.m26863b().m26871j(0, this, false);
            }
            if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
                if (this.f41920h == null) {
                    this.f41920h = new C0135a();
                }
                this.f41920h.mo316c(C1369o.m2315l(null, getLibraryStateObserver()).m32279j(new C2444A(3), new C11497D0().m15767a()));
            } else {
                setEnableButton(true);
            }
            C12357a.m16321q(getProgressListener());
            return;
        }
        c cVar = this.f41916d;
        if (cVar != null) {
            C12357a.m16325u(cVar);
        }
        if (C20390b.m26863b().m26866e(this)) {
            C20390b.m26863b().m26873l(this);
        }
        C0135a c0135a = this.f41920h;
        if (c0135a != null) {
            c0135a.m317d();
        }
    }

    public void setAvailable(boolean z10) {
        this.f41914b.mo11688j0(C13449BR.isAvailable, Boolean.valueOf(z10));
    }

    public void setDownloading(boolean z10) {
        this.f41913a.setDownloading(z10);
    }

    public void setEnableButton(boolean z10) {
        if (z10 == this.f41918f) {
            return;
        }
        if (z10) {
            mo15837e();
        } else {
            mo15835c();
        }
        this.f41918f = z10;
    }

    public void setIsItemSelected(boolean z10) {
        this.f41914b.mo11688j0(C13449BR.isItemSelected, Boolean.valueOf(z10));
    }

    public void setIsShowOffYourPlaylistMode(boolean z10) {
        this.f41914b.mo11688j0(C13449BR.isShowOffYourPlaylistMode, Boolean.valueOf(z10));
    }

    public void setLoading(boolean z10) {
        this.f41914b.mo11688j0(C13449BR.progress, Float.valueOf(-1.0f));
        this.f41913a.setLoading(z10);
    }

    public void setState(int i10) {
        int i11 = this.f41915c;
        if (i11 == i10) {
            setActionEnabled(i11);
            this.f41914b.mo11688j0(92, this.f41913a);
            return;
        }
        this.f41915c = i10;
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                setDownloading(true);
                C12357a.m16321q(getProgressListener());
                setClickable(false);
            } else if (i10 == 3) {
                setLoading(false);
                setDownloading(false);
                setClickable(false);
            } else if (i10 != 4) {
                setClickable(false);
            } else {
                setLoading(true);
                setClickable(true);
            }
            z10 = true;
        } else {
            setLoading(false);
            setDownloading(false);
        }
        setActionEnabled(this.f41915c);
        this.f41914b.mo11688j0(92, this.f41913a);
        if (!(this instanceof PageHeaderActionButton)) {
            this.f41914b.mo11688j0(C13449BR.isTrackActionVisible, Boolean.valueOf(z10));
        } else {
            this.f41914b.mo11688j0(C13449BR.isTrackActionVisible, Boolean.TRUE);
            setClickable(true);
        }
    }

    public void setSwipingActionSupported(boolean z10) {
        this.f41914b.mo11688j0(C13449BR.isSwipingActionSupported, Boolean.valueOf(z10));
    }

    public AbstractC11598a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AbstractC11598a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41915c = 100;
        this.f41918f = true;
        if (context instanceof BaseActivity) {
            this.f41919g = new WeakReference<>(((BaseActivity) context).f42357q0);
        }
        setFocusable(true);
    }

    public void onEventMainThread(AddDownloadStateButtonDownloadedEvent addDownloadStateButtonDownloadedEvent) {
        if (m15884g(addDownloadStateButtonDownloadedEvent)) {
            this.f41913a.setProgress(-1.0f);
            setState(3);
        }
    }

    public void onEventMainThread(AddDownloadStateButtonDownloadEvent addDownloadStateButtonDownloadEvent) {
        if (m15884g(addDownloadStateButtonDownloadEvent)) {
            setState(1);
        }
    }

    public void onEventMainThread(AddDownloadStateButtonDownloadingEvent addDownloadStateButtonDownloadingEvent) {
        if (m15884g(addDownloadStateButtonDownloadingEvent)) {
            setState(2);
        }
    }

    public void onEventMainThread(DownloadServiceProgressAvailableEvent downloadServiceProgressAvailableEvent) {
        InterfaceC0870b<InterfaceC23302c, Boolean> interfaceC0870bM16328a = downloadServiceProgressAvailableEvent.m16328a();
        if (this.f41913a == null || interfaceC0870bM16328a == null) {
            return;
        }
        try {
            InterfaceC23302c progressListener = getProgressListener();
            BaseContentItem item = this.f41913a;
            C12357a c12357a = C12357a.f44236a;
            C19981l.m26525g(item, "item");
            interfaceC0870bM16328a.mo1534a(Boolean.valueOf(item.getPersistentId() != 0), progressListener);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo15835c() {
    }

    /* JADX INFO: renamed from: e */
    public void mo15837e() {
    }
}
