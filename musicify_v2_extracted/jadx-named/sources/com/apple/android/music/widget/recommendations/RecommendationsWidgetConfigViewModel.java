package com.apple.android.music.widget.recommendations;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.SavedStateHandle;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.RecommendationType;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import mc.C20618O;
import p048C4.C0558f;
import p106Ei.C1151k0;
import p347Qb.C4777a;
import p388Sa.C5780Q;
import p658gc.C18715d;
import p984z0.InterfaceC25623t0;
import sc.C23170k;
import vc.C23738q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0094@¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0011\u0010\fR/\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0010R+\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0010R7\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R/\u0010+\u001a\u0004\u0018\u00010%2\b\u0010\u0012\u001a\u0004\u0018\u00010%8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0014\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R7\u00100\u001a\b\u0012\u0004\u0012\u00020,0\u001d2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020,0\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010\u0014\u001a\u0004\b.\u0010!\"\u0004\b/\u0010#R\u001c\u00102\u001a\b\u0012\u0004\u0012\u0002010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u0004\u0018\u0001018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0013\u00108\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b7\u0010\u0016¨\u0006;"}, m26487d2 = {"Lcom/apple/android/music/widget/recommendations/RecommendationsWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "refreshPreviewContent", "()V", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "canonicalKind", "selectDataSource", "(Ljava/lang/String;)V", "saveSelections", "<set-?>", "dataSourceId$delegate", "Lz0/t0;", "getDataSourceId", "()Ljava/lang/String;", "setDataSourceId", "dataSourceId", "previewTitle$delegate", "getPreviewTitle", "setPreviewTitle", "previewTitle", "", "Lsc/k;", "previewItems$delegate", "getPreviewItems", "()Ljava/util/List;", "setPreviewItems", "(Ljava/util/List;)V", "previewItems", "", "previewErrorReason$delegate", "getPreviewErrorReason", "()Ljava/lang/Integer;", "setPreviewErrorReason", "(Ljava/lang/Integer;)V", "previewErrorReason", "LSa/Q;", "dataSourceOptions$delegate", "getDataSourceOptions", "setDataSourceOptions", "dataSourceOptions", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "allRecommendations", "Ljava/util/List;", "getSelectedRecommendation", "()Lcom/apple/android/music/mediaapi/models/Recommendation;", "selectedRecommendation", "getDataSourceTitle", "dataSourceTitle", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RecommendationsWidgetConfigViewModel extends WidgetConfigViewModel {
    public static final int $stable = 8;
    private static final String ENTITIES_SHELF_RELATIONSHIP = "contents";
    private static final int PREVIEW_ITEM_COUNT = 4;
    private List<? extends Recommendation> allRecommendations;

    /* JADX INFO: renamed from: dataSourceId$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 dataSourceId;

    /* JADX INFO: renamed from: dataSourceOptions$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 dataSourceOptions;

    /* JADX INFO: renamed from: previewErrorReason$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewErrorReason;

    /* JADX INFO: renamed from: previewItems$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewItems;

    /* JADX INFO: renamed from: previewTitle$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 previewTitle;

    /* JADX INFO: renamed from: com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel", m24904f = "RecommendationsWidgetConfigViewModel.kt", m24905l = {54, 73}, m24906m = "loadPreview")
    public static final class C15652b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public RecommendationsWidgetConfigViewModel f53052a;

        /* JADX INFO: renamed from: b */
        public RecommendationsWidgetConfigViewModel f53053b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f53054c;

        /* JADX INFO: renamed from: e */
        public int f53056e;

        public C15652b(Continuation<? super C15652b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f53054c = obj;
            this.f53056e |= Integer.MIN_VALUE;
            return RecommendationsWidgetConfigViewModel.this.loadPreview(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel", m24904f = "RecommendationsWidgetConfigViewModel.kt", m24905l = {90, 91}, m24906m = "saveSelections")
    public static final class C15653c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public RecommendationsWidgetConfigViewModel f53057a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f53058b;

        /* JADX INFO: renamed from: d */
        public int f53060d;

        public C15653c(Continuation<? super C15653c> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f53058b = obj;
            this.f53060d |= Integer.MIN_VALUE;
            return RecommendationsWidgetConfigViewModel.this.saveSelections(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationsWidgetConfigViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
        this.dataSourceId = C0558f.m1093h(null);
        this.previewTitle = C0558f.m1093h("");
        C10085x c10085x = C10085x.f36819a;
        this.previewItems = C0558f.m1093h(c10085x);
        this.previewErrorReason = C0558f.m1093h(null);
        this.dataSourceOptions = C0558f.m1093h(c10085x);
        this.allRecommendations = c10085x;
    }

    private final Recommendation getSelectedRecommendation() {
        Object obj;
        Object next;
        Attributes attributes;
        Iterator<T> it = this.allRecommendations.iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                attributes = ((Recommendation) next).getAttributes();
            }
            return (Recommendation) obj;
        } while (!C19981l.m26521c(attributes != null ? attributes.getCanonicalKind() : null, getDataSourceId()));
        obj = next;
        return (Recommendation) obj;
    }

    private final void refreshPreviewContent() {
        Recommendation selectedRecommendation = getSelectedRecommendation();
        if (selectedRecommendation == null) {
            return;
        }
        setPreviewErrorReason(null);
        String title = selectedRecommendation.getTitle();
        if (title == null) {
            title = "";
        }
        setPreviewTitle(title);
        C23738q.f79413c.getClass();
        ArrayList arrayListM30084j = C23738q.m30084j(selectedRecommendation);
        List<C23170k> listM1888k = arrayListM30084j != null ? C1151k0.m1888k(4, arrayListM30084j) : null;
        if (listM1888k == null) {
            listM1888k = C10085x.f36819a;
        }
        setPreviewItems(listM1888k);
    }

    private final void setDataSourceId(String str) {
        this.dataSourceId.setValue(str);
    }

    private final void setDataSourceOptions(List<C5780Q> list) {
        this.dataSourceOptions.setValue(list);
    }

    private final void setPreviewErrorReason(Integer num) {
        this.previewErrorReason.setValue(num);
    }

    private final void setPreviewItems(List<C23170k> list) {
        this.previewItems.setValue(list);
    }

    private final void setPreviewTitle(String str) {
        this.previewTitle.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getDataSourceId() {
        return (String) this.dataSourceId.getValue();
    }

    public final List<C5780Q> getDataSourceOptions() {
        return (List) this.dataSourceOptions.getValue();
    }

    public final String getDataSourceTitle() {
        Recommendation selectedRecommendation = getSelectedRecommendation();
        if (selectedRecommendation != null) {
            return selectedRecommendation.getTitle();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer getPreviewErrorReason() {
        return (Integer) this.previewErrorReason.getValue();
    }

    public final List<C23170k> getPreviewItems() {
        return (List) this.previewItems.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPreviewTitle() {
        return (String) this.previewTitle.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:? A[LOOP:0: B:95:0x01ba->B:111:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0174  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:82:0x018c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0196  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01cc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List<? extends com.apple.android.music.mediaapi.models.Recommendation>] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.ArrayList] */
    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    public Object loadPreview(Continuation<? super Unit> continuation) throws Exception {
        C15652b c15652b;
        RecommendationsWidgetConfigViewModel recommendationsWidgetConfigViewModel;
        ?? arrayList;
        RecommendationsWidgetConfigViewModel recommendationsWidgetConfigViewModel2;
        RecommendationsWidgetConfigViewModel recommendationsWidgetConfigViewModel3;
        C5780Q c5780q;
        String canonicalKind;
        Relationship relationship;
        String moduleName;
        List<? extends Recommendation> list;
        Iterator it;
        Attributes attributes;
        String canonicalKind2;
        Iterator it2;
        Attributes attributes2;
        String canonicalKind3;
        if (continuation instanceof C15652b) {
            c15652b = (C15652b) continuation;
            int i10 = c15652b.f53056e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15652b.f53056e = i10 - Integer.MIN_VALUE;
            } else {
                c15652b = new C15652b(continuation);
            }
        } else {
            c15652b = new C15652b(continuation);
        }
        Object objM30086l = c15652b.f53054c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15652b.f53056e;
        String str = null;
        if (i11 == 0) {
            C8541r.m11034b(objM30086l);
            C20618O.f66915a.getClass();
            C4777a.f15977a.getClass();
            if (!C4777a.m7054h()) {
                setPreviewTitleRes(new Integer(R.string.appwidget_name_recommendations));
                setPreviewErrorReason(new Integer(R.string.appwidget_state_no_subscription));
                return Unit.f64582a;
            }
            C23738q c23738q = C23738q.f79413c;
            c23738q.getClass();
            ArrayList arrayList2 = C23738q.f79418h;
            c15652b.f53052a = this;
            c15652b.f53053b = this;
            c15652b.f53056e = 1;
            objM30086l = c23738q.m30086l(arrayList2, c15652b);
            if (objM30086l != enumC18475a) {
                recommendationsWidgetConfigViewModel = this;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = c15652b.f53053b;
            recommendationsWidgetConfigViewModel = c15652b.f53052a;
            C8541r.m11034b(objM30086l);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            recommendationsWidgetConfigViewModel2 = c15652b.f53053b;
            recommendationsWidgetConfigViewModel3 = c15652b.f53052a;
            C8541r.m11034b(objM30086l);
        }
        moduleName = (String) objM30086l;
        if (moduleName == null) {
            moduleName = RecommendationType.TOP_PICKS.getModuleName();
            list = recommendationsWidgetConfigViewModel3.allRecommendations;
            if ((list instanceof Collection) && list.isEmpty()) {
                moduleName = null;
                break;
            }
            it = list.iterator();
            do {
                if (!it.hasNext()) {
                    moduleName = null;
                    break;
                }
                attributes = ((Recommendation) it.next()).getAttributes();
                if (attributes != null) {
                    canonicalKind2 = attributes.getCanonicalKind();
                } else {
                    canonicalKind2 = null;
                }
            } while (!C19981l.m26521c(canonicalKind2, moduleName));
            if (moduleName == null) {
                it2 = recommendationsWidgetConfigViewModel3.allRecommendations.iterator();
                while (it2.hasNext()) {
                    attributes2 = ((Recommendation) it2.next()).getAttributes();
                    if (attributes2 != null) {
                        canonicalKind3 = attributes2.getCanonicalKind();
                    } else {
                        canonicalKind3 = null;
                    }
                    if (canonicalKind3 != null) {
                        str = canonicalKind3;
                        break;
                    }
                }
                moduleName = str;
            }
        }
        recommendationsWidgetConfigViewModel2.setDataSourceId(moduleName);
        recommendationsWidgetConfigViewModel = recommendationsWidgetConfigViewModel3;
        recommendationsWidgetConfigViewModel.refreshPreviewContent();
        return Unit.f64582a;
        List list2 = (List) objM30086l;
        if (list2 != null) {
            arrayList = new ArrayList();
            for (Object obj : list2) {
                Map<String, Relationship> relationships = ((Recommendation) obj).getRelationships();
                MediaEntity[] entities = (relationships == null || (relationship = relationships.get("contents")) == null) ? null : relationship.getEntities();
                if (entities != null && entities.length != 0) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = C10085x.f36819a;
        }
        this.allRecommendations = arrayList;
        if (recommendationsWidgetConfigViewModel.allRecommendations.isEmpty()) {
            recommendationsWidgetConfigViewModel.setPreviewTitleRes(new Integer(R.string.appwidget_name_recommendations));
            C18715d c18715dM24829d = C18715d.m24829d();
            Application application = recommendationsWidgetConfigViewModel.getApplication();
            c18715dM24829d.getClass();
            recommendationsWidgetConfigViewModel.setPreviewErrorReason(C18715d.m24831f(application) ? null : new Integer(R.string.appwidget_state_offline));
            return Unit.f64582a;
        }
        List<? extends Recommendation> list3 = recommendationsWidgetConfigViewModel.allRecommendations;
        ArrayList arrayList3 = new ArrayList();
        for (Recommendation recommendation : list3) {
            Attributes attributes3 = recommendation.getAttributes();
            if (attributes3 == null || (canonicalKind = attributes3.getCanonicalKind()) == null) {
                c5780q = null;
            } else {
                String title = recommendation.getTitle();
                if (title == null) {
                    title = canonicalKind;
                }
                c5780q = new C5780Q(canonicalKind, title, null);
            }
            if (c5780q != null) {
                arrayList3.add(c5780q);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (hashSet.add(((C5780Q) obj2).f19479a)) {
                arrayList4.add(obj2);
            }
        }
        recommendationsWidgetConfigViewModel.setDataSourceOptions(arrayList4);
        if (recommendationsWidgetConfigViewModel.getDataSourceId() == null) {
            C23738q c23738q2 = C23738q.f79413c;
            int appWidgetId = recommendationsWidgetConfigViewModel.getAppWidgetId();
            c15652b.f53052a = recommendationsWidgetConfigViewModel;
            c15652b.f53053b = recommendationsWidgetConfigViewModel;
            c15652b.f53056e = 2;
            objM30086l = c23738q2.m27191b(appWidgetId, c15652b);
            if (objM30086l != enumC18475a) {
                recommendationsWidgetConfigViewModel2 = recommendationsWidgetConfigViewModel;
                recommendationsWidgetConfigViewModel3 = recommendationsWidgetConfigViewModel2;
                moduleName = (String) objM30086l;
                if (moduleName == null) {
                    moduleName = RecommendationType.TOP_PICKS.getModuleName();
                    list = recommendationsWidgetConfigViewModel3.allRecommendations;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                moduleName = null;
                                break;
                            }
                            attributes = ((Recommendation) it.next()).getAttributes();
                            if (attributes != null) {
                                canonicalKind2 = attributes.getCanonicalKind();
                            } else {
                                canonicalKind2 = null;
                            }
                        } while (!C19981l.m26521c(canonicalKind2, moduleName));
                    } else {
                        it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                moduleName = null;
                                break;
                            }
                            attributes = ((Recommendation) it.next()).getAttributes();
                            if (attributes != null) {
                                canonicalKind2 = attributes.getCanonicalKind();
                            } else {
                                canonicalKind2 = null;
                            }
                        } while (!C19981l.m26521c(canonicalKind2, moduleName));
                    }
                    if (moduleName == null) {
                        it2 = recommendationsWidgetConfigViewModel3.allRecommendations.iterator();
                        while (it2.hasNext()) {
                            attributes2 = ((Recommendation) it2.next()).getAttributes();
                            if (attributes2 != null) {
                                canonicalKind3 = attributes2.getCanonicalKind();
                            } else {
                                canonicalKind3 = null;
                            }
                            if (canonicalKind3 != null) {
                                str = canonicalKind3;
                                break;
                            }
                        }
                        moduleName = str;
                    }
                }
                recommendationsWidgetConfigViewModel2.setDataSourceId(moduleName);
                recommendationsWidgetConfigViewModel = recommendationsWidgetConfigViewModel3;
            }
            return enumC18475a;
        }
        recommendationsWidgetConfigViewModel.refreshPreviewContent();
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (r7.m27197i(r2, r4, r6, r0) == r1) goto L21;
     */
    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object saveSelections(Continuation<? super Unit> continuation) {
        C15653c c15653c;
        if (continuation instanceof C15653c) {
            c15653c = (C15653c) continuation;
            int i10 = c15653c.f53060d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15653c.f53060d = i10 - Integer.MIN_VALUE;
            } else {
                c15653c = new C15653c(continuation);
            }
        } else {
            c15653c = new C15653c(continuation);
        }
        Object obj = c15653c.f53058b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15653c.f53060d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c15653c.f53057a = this;
            c15653c.f53060d = 1;
            if (super.saveSelections(c15653c) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = c15653c.f53057a;
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        C23738q c23738q = C23738q.f79413c;
        int appWidgetId = this.getAppWidgetId();
        String dataSourceId = this.getDataSourceId();
        Recommendation selectedRecommendation = this.getSelectedRecommendation();
        c15653c.f53057a = null;
        c15653c.f53060d = 2;
    }

    public final void selectDataSource(String canonicalKind) {
        C19981l.m26525g(canonicalKind, "canonicalKind");
        if (canonicalKind.equals(getDataSourceId())) {
            return;
        }
        setDataSourceId(canonicalKind);
        refreshPreviewContent();
    }
}
