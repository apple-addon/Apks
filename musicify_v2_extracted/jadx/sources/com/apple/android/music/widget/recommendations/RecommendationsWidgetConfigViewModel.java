package com.apple.android.music.widget.recommendations;

import C4.f;
import Ei.k0;
import Sa.Q;
import android.app.Application;
import androidx.lifecycle.SavedStateHandle;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.RecommendationType;
import com.apple.android.music.widget.WidgetConfigViewModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.x;
import p129fi.a;
import p144gc.d;
import p150gi.e;
import p263mc.O;
import p383sc.k;
import p439vc.q;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0094@¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0011\u0010\fR/\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0010R+\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0010R7\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R/\u0010+\u001a\u0004\u0018\u00010%2\b\u0010\u0012\u001a\u0004\u0018\u00010%8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0014\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R7\u00100\u001a\b\u0012\u0004\u0012\u00020,0\u001d2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020,0\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010\u0014\u001a\u0004\b.\u0010!\"\u0004\b/\u0010#R\u001c\u00102\u001a\b\u0012\u0004\u0012\u0002010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u0004\u0018\u0001018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0013\u00108\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b7\u0010\u0016¨\u0006;"}, d2 = {"Lcom/apple/android/music/widget/recommendations/RecommendationsWidgetConfigViewModel;", "Lcom/apple/android/music/widget/WidgetConfigViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "refreshPreviewContent", "()V", "loadPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "canonicalKind", "selectDataSource", "(Ljava/lang/String;)V", "saveSelections", "<set-?>", "dataSourceId$delegate", "Lz0/t0;", "getDataSourceId", "()Ljava/lang/String;", "setDataSourceId", "dataSourceId", "previewTitle$delegate", "getPreviewTitle", "setPreviewTitle", "previewTitle", "", "Lsc/k;", "previewItems$delegate", "getPreviewItems", "()Ljava/util/List;", "setPreviewItems", "(Ljava/util/List;)V", "previewItems", "", "previewErrorReason$delegate", "getPreviewErrorReason", "()Ljava/lang/Integer;", "setPreviewErrorReason", "(Ljava/lang/Integer;)V", "previewErrorReason", "LSa/Q;", "dataSourceOptions$delegate", "getDataSourceOptions", "setDataSourceOptions", "dataSourceOptions", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "allRecommendations", "Ljava/util/List;", "getSelectedRecommendation", "()Lcom/apple/android/music/mediaapi/models/Recommendation;", "selectedRecommendation", "getDataSourceTitle", "dataSourceTitle", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecommendationsWidgetConfigViewModel extends WidgetConfigViewModel {
    public static final int $stable = 8;
    private static final String ENTITIES_SHELF_RELATIONSHIP = "contents";
    private static final int PREVIEW_ITEM_COUNT = 4;
    private List<? extends Recommendation> allRecommendations;

    /* JADX INFO: renamed from: dataSourceId$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 dataSourceId;

    /* JADX INFO: renamed from: dataSourceOptions$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 dataSourceOptions;

    /* JADX INFO: renamed from: previewErrorReason$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewErrorReason;

    /* JADX INFO: renamed from: previewItems$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewItems;

    /* JADX INFO: renamed from: previewTitle$delegate, reason: from kotlin metadata */
    private final InterfaceC7000t0 previewTitle;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel", f = "RecommendationsWidgetConfigViewModel.kt", l = {54, 73}, m = "loadPreview")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecommendationsWidgetConfigViewModel f51664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecommendationsWidgetConfigViewModel f51665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f51666c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51668e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f51666c = obj;
            this.f51668e |= Integer.MIN_VALUE;
            return RecommendationsWidgetConfigViewModel.this.loadPreview(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel", f = "RecommendationsWidgetConfigViewModel.kt", l = {90, 91}, m = "saveSelections")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecommendationsWidgetConfigViewModel f51669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f51670b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f51672d;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f51670b = obj;
            this.f51672d |= Integer.MIN_VALUE;
            return RecommendationsWidgetConfigViewModel.this.saveSelections(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationsWidgetConfigViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application, savedStateHandle);
        l.g(application, "application");
        l.g(savedStateHandle, "savedStateHandle");
        this.dataSourceId = f.h(null);
        this.previewTitle = f.h("");
        x xVar = x.f36258a;
        this.previewItems = f.h(xVar);
        this.previewErrorReason = f.h(null);
        this.dataSourceOptions = f.h(xVar);
        this.allRecommendations = xVar;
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
        } while (!l.c(attributes != null ? attributes.getCanonicalKind() : null, getDataSourceId()));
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
        q.f77654c.getClass();
        ArrayList arrayListJ = q.j(selectedRecommendation);
        List<k> listK = arrayListJ != null ? k0.k(4, arrayListJ) : null;
        if (listK == null) {
            listK = x.f36258a;
        }
        setPreviewItems(listK);
    }

    private final void setDataSourceId(String str) {
        this.dataSourceId.setValue(str);
    }

    private final void setDataSourceOptions(List<Q> list) {
        this.dataSourceOptions.setValue(list);
    }

    private final void setPreviewErrorReason(Integer num) {
        this.previewErrorReason.setValue(num);
    }

    private final void setPreviewItems(List<k> list) {
        this.previewItems.setValue(list);
    }

    private final void setPreviewTitle(String str) {
        this.previewTitle.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getDataSourceId() {
        return (String) this.dataSourceId.getValue();
    }

    public final List<Q> getDataSourceOptions() {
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

    public final List<k> getPreviewItems() {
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
        b bVar;
        RecommendationsWidgetConfigViewModel recommendationsWidgetConfigViewModel;
        ?? arrayList;
        RecommendationsWidgetConfigViewModel recommendationsWidgetConfigViewModel2;
        RecommendationsWidgetConfigViewModel recommendationsWidgetConfigViewModel3;
        Q q2;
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
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f51668e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f51668e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objL = bVar.f51666c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = bVar.f51668e;
        String str = null;
        if (i11 == 0) {
            r.b(objL);
            O.f65263a.getClass();
            Qb.a.f15781a.getClass();
            if (!Qb.a.h()) {
                setPreviewTitleRes(new Integer(R.string.appwidget_name_recommendations));
                setPreviewErrorReason(new Integer(R.string.appwidget_state_no_subscription));
                return Unit.f62964a;
            }
            q qVar = q.f77654c;
            qVar.getClass();
            ArrayList arrayList2 = q.f77659h;
            bVar.f51664a = this;
            bVar.f51665b = this;
            bVar.f51668e = 1;
            objL = qVar.l(arrayList2, bVar);
            if (objL != aVar) {
                recommendationsWidgetConfigViewModel = this;
            }
            return aVar;
        }
        if (i11 == 1) {
            this = bVar.f51665b;
            recommendationsWidgetConfigViewModel = bVar.f51664a;
            r.b(objL);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            recommendationsWidgetConfigViewModel2 = bVar.f51665b;
            recommendationsWidgetConfigViewModel3 = bVar.f51664a;
            r.b(objL);
        }
        moduleName = (String) objL;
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
            } while (!l.c(canonicalKind2, moduleName));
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
        return Unit.f62964a;
        List list2 = (List) objL;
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
            arrayList = x.f36258a;
        }
        this.allRecommendations = arrayList;
        if (recommendationsWidgetConfigViewModel.allRecommendations.isEmpty()) {
            recommendationsWidgetConfigViewModel.setPreviewTitleRes(new Integer(R.string.appwidget_name_recommendations));
            d dVarD = d.d();
            Application application = recommendationsWidgetConfigViewModel.getApplication();
            dVarD.getClass();
            recommendationsWidgetConfigViewModel.setPreviewErrorReason(d.f(application) ? null : new Integer(R.string.appwidget_state_offline));
            return Unit.f62964a;
        }
        List<? extends Recommendation> list3 = recommendationsWidgetConfigViewModel.allRecommendations;
        ArrayList arrayList3 = new ArrayList();
        for (Recommendation recommendation : list3) {
            Attributes attributes3 = recommendation.getAttributes();
            if (attributes3 == null || (canonicalKind = attributes3.getCanonicalKind()) == null) {
                q2 = null;
            } else {
                String title = recommendation.getTitle();
                if (title == null) {
                    title = canonicalKind;
                }
                q2 = new Q(canonicalKind, title, null);
            }
            if (q2 != null) {
                arrayList3.add(q2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (hashSet.add(((Q) obj2).f19232a)) {
                arrayList4.add(obj2);
            }
        }
        recommendationsWidgetConfigViewModel.setDataSourceOptions(arrayList4);
        if (recommendationsWidgetConfigViewModel.getDataSourceId() == null) {
            q qVar2 = q.f77654c;
            int appWidgetId = recommendationsWidgetConfigViewModel.getAppWidgetId();
            bVar.f51664a = recommendationsWidgetConfigViewModel;
            bVar.f51665b = recommendationsWidgetConfigViewModel;
            bVar.f51668e = 2;
            objL = qVar2.b(appWidgetId, bVar);
            if (objL != aVar) {
                recommendationsWidgetConfigViewModel2 = recommendationsWidgetConfigViewModel;
                recommendationsWidgetConfigViewModel3 = recommendationsWidgetConfigViewModel2;
                moduleName = (String) objL;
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
                        } while (!l.c(canonicalKind2, moduleName));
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
                        } while (!l.c(canonicalKind2, moduleName));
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
            return aVar;
        }
        recommendationsWidgetConfigViewModel.refreshPreviewContent();
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (r7.i(r2, r4, r6, r0) == r1) goto L21;
     */
    @Override // com.apple.android.music.widget.WidgetConfigViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveSelections(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel.c
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel$c r0 = (com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel.c) r0
            int r1 = r0.f51672d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51672d = r1
            goto L18
        L13:
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel$c r0 = new com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f51670b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f51672d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r7)
            goto L60
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r6 = r0.f51669a
            p020ai.r.b(r7)
            goto L46
        L38:
            p020ai.r.b(r7)
            r0.f51669a = r6
            r0.f51672d = r4
            java.lang.Object r7 = super.saveSelections(r0)
            if (r7 != r1) goto L46
            goto L5f
        L46:
            vc.q r7 = p439vc.q.f77654c
            int r2 = r6.getAppWidgetId()
            java.lang.String r4 = r6.getDataSourceId()
            com.apple.android.music.mediaapi.models.Recommendation r6 = r6.getSelectedRecommendation()
            r5 = 0
            r0.f51669a = r5
            r0.f51672d = r3
            java.lang.Object r6 = r7.i(r2, r4, r6, r0)
            if (r6 != r1) goto L60
        L5f:
            return r1
        L60:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel.saveSelections(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void selectDataSource(String canonicalKind) {
        l.g(canonicalKind, "canonicalKind");
        if (canonicalKind.equals(getDataSourceId())) {
            return;
        }
        setDataSourceId(canonicalKind);
        refreshPreviewContent();
    }
}
