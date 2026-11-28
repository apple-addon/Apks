package com.apple.android.music.room;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10075n;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.C10553D1;
import com.apple.android.music.C10558E1;
import com.apple.android.music.C10597V;
import com.apple.android.music.C10603Y;
import com.apple.android.music.C10656c0;
import com.apple.android.music.InterfaceC10631b0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.library3.C12960X0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C17183j2;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p060Cg.C0638a;
import p157H6.C1901b;
import p195J3.C2452E;
import p196J4.C2570G0;
import p196J4.C2651W2;
import p485X8.C7698N;
import p485X8.C7713b0;
import p485X8.C7719e0;
import p485X8.C7721f0;
import p485X8.C7723g0;
import p485X8.C7735m0;
import p579c8.C10151b;
import p609e.ActivityC18198i;
import p803oi.InterfaceC21222a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/room/MultiRoomEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Le/i;", "context", "", "recommendationId", "Lkotlin/Function0;", "", "onHeaderVisible", "onHeaderInvisible", "<init>", "(Le/i;Ljava/lang/String;Loi/a;Loi/a;)V", "data", "buildModels", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Le/i;", "Ljava/lang/String;", "Loi/a;", "LX8/m0;", "editorialModel", "LX8/m0;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MultiRoomEpoxyController extends TypedEpoxyController<MediaEntity> {
    public static final int $stable = 8;
    private static final String TAG = "MultiRoomEpoxyController";
    private final ActivityC18198i context;
    private final C7735m0 editorialModel;
    private final InterfaceC21222a<Unit> onHeaderInvisible;
    private final InterfaceC21222a<Unit> onHeaderVisible;
    private final String recommendationId;

    public /* synthetic */ MultiRoomEpoxyController(ActivityC18198i activityC18198i, String str, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, int i10, C19976g c19976g) {
        this(activityC18198i, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : interfaceC21222a, (i10 & 8) != 0 ? null : interfaceC21222a2);
    }

    private static final Unit buildModels$lambda$1(MultiRoomEpoxyController multiRoomEpoxyController, InterfaceC10631b0 addHeaderBArtwork) {
        C19981l.m26525g(addHeaderBArtwork, "$this$addHeaderBArtwork");
        addHeaderBArtwork.mo15234a(new C2570G0(multiRoomEpoxyController, 4));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$1$lambda$0(MultiRoomEpoxyController multiRoomEpoxyController, C10656c0 c10656c0, AbstractC10432l.a aVar, int i10) {
        InterfaceC21222a<Unit> interfaceC21222a;
        if (i10 != 0) {
            if (i10 == 1 && (interfaceC21222a = multiRoomEpoxyController.onHeaderInvisible) != null) {
                interfaceC21222a.invoke();
                return;
            }
            return;
        }
        InterfaceC21222a<Unit> interfaceC21222a2 = multiRoomEpoxyController.onHeaderVisible;
        if (interfaceC21222a2 != null) {
            interfaceC21222a2.invoke();
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C14578h c14578h = this.editorialModel.f26406g;
        c14578h.getClass();
        C10151b c10151b = c14578h.f49995b;
        c10151b.mo14697c(recyclerView);
        c10151b.mo14696a(recyclerView);
        c14578h.f49994a.add(recyclerView);
        C14578h.a aVar = c14578h.f49996c;
        recyclerView.removeOnAttachStateChangeListener(aVar);
        recyclerView.addOnAttachStateChangeListener(aVar);
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33596b0 = true;
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C14578h c14578h = this.editorialModel.f26406g;
        c14578h.getClass();
        c14578h.f49995b.mo14697c(recyclerView);
        c14578h.f49994a.remove(recyclerView);
        recyclerView.removeOnAttachStateChangeListener(c14578h.f49996c);
    }

    public MultiRoomEpoxyController(ActivityC18198i context, String str, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2) {
        C19981l.m26525g(context, "context");
        this.context = context;
        this.recommendationId = str;
        this.onHeaderVisible = interfaceC21222a;
        this.onHeaderInvisible = interfaceC21222a2;
        this.editorialModel = new C7735m0(context);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:107:0x0226 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0228  */
    /* JADX WARN: Code duplicated, block: B:166:0x02df  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:174:0x030a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0381  */
    /* JADX WARN: Code duplicated, block: B:178:0x0389  */
    /* JADX WARN: Code duplicated, block: B:179:0x0416  */
    /* JADX WARN: Code duplicated, block: B:181:0x0426  */
    /* JADX WARN: Code duplicated, block: B:188:0x0455  */
    /* JADX WARN: Code duplicated, block: B:189:0x0457  */
    /* JADX WARN: Code duplicated, block: B:255:0x0645  */
    /* JADX WARN: Code duplicated, block: B:311:0x0709  */
    /* JADX WARN: Code duplicated, block: B:316:0x071b  */
    /* JADX WARN: Code duplicated, block: B:321:0x072d  */
    /* JADX WARN: Code duplicated, block: B:322:0x0736  */
    /* JADX WARN: Code duplicated, block: B:331:0x075b  */
    /* JADX WARN: Code duplicated, block: B:416:0x0890  */
    /* JADX WARN: Code duplicated, block: B:417:0x0899  */
    /* JADX WARN: Code duplicated, block: B:491:0x0429 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01d2  */
    /* JADX WARN: Instruction removed from duplicated block: B:174:0x030a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:178:0x0389, please report this as an issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(MediaEntity data) {
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        int i10;
        MediaEntity[] mediaEntityArr;
        int i11;
        int i12;
        int i13;
        C7735m0 c7735m0;
        Map<String, Relationship> relationships2;
        MediaEntity[] entities2;
        ActivityC18198i activityC18198i;
        C11950t0 c11950t0M10219l;
        int i14;
        ArrayList arrayList;
        int length;
        int i15;
        MediaEntity mediaEntity;
        C10553D1 c10553d1;
        Relationship relationship2;
        C10558E1 c10558e1;
        Relationship relationship3;
        Map<String, Relationship> relationships3;
        Integer numValueOf;
        Relationship relationship4;
        MediaEntity[] entities3;
        MediaEntity mediaEntity2;
        Relationship relationship5;
        MediaEntity[] entities4;
        MediaEntity mediaEntity3;
        Link[] links;
        Title title;
        Title title2;
        Artwork uber;
        MultiRoomEpoxyController multiRoomEpoxyController = this;
        MediaEntity mediaEntity4 = data;
        int i16 = 1;
        if (mediaEntity4 != null) {
            multiRoomEpoxyController.editorialModel.getClass();
            Attributes attributes = mediaEntity4.getAttributes();
            Objects.toString(attributes != null ? attributes.getUber() : null);
            C10656c0 c10656c0 = new C10656c0();
            c10656c0.m14988p("header_artwork");
            Attributes attributes2 = mediaEntity4.getAttributes();
            String url = (attributes2 == null || (uber = attributes2.getUber()) == null) ? null : uber.getUrl();
            c10656c0.m14991t();
            c10656c0.f39568l = url;
            Attributes attributes3 = mediaEntity4.getAttributes();
            String stringForDisplay = (attributes3 == null || (title2 = attributes3.getTitle()) == null) ? null : title2.getStringForDisplay();
            c10656c0.m14991t();
            c10656c0.f39570y = stringForDisplay;
            c10656c0.m14991t();
            c10656c0.f39569x = true;
            buildModels$lambda$1(multiRoomEpoxyController, c10656c0);
            multiRoomEpoxyController.add(c10656c0);
        }
        if (mediaEntity4 == null || (relationships = mediaEntity4.getRelationships()) == null || (relationship = relationships.get("children")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        int length2 = entities.length;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i19 < length2) {
            MediaEntity mediaEntity5 = entities[i19];
            int i20 = i18 + 1;
            Attributes attributes4 = mediaEntity5.getAttributes();
            if (attributes4 != null) {
                attributes4.getEditorialElementKind();
            }
            Attributes attributes5 = mediaEntity5.getAttributes();
            if (attributes5 != null && (title = attributes5.getTitle()) != null) {
                title.getStringForDisplay();
            }
            Attributes attributes6 = mediaEntity5.getAttributes();
            if (attributes6 != null) {
                attributes6.getLockupStyle();
            }
            boolean z10 = multiRoomEpoxyController.context.getResources().getBoolean(R.bool.is_tablet);
            if (C19981l.m26521c(mediaEntity5.getKind(), "404")) {
                if (i18 == 0) {
                    C7735m0.m10218h(multiRoomEpoxyController.editorialModel, mediaEntity4, multiRoomEpoxyController, 4);
                }
                C7735m0.m10218h(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, 12);
            } else {
                if (C19981l.m26521c(mediaEntity5.getKind(), "405")) {
                    C7735m0 c7735m1 = multiRoomEpoxyController.editorialModel;
                    c7735m1.getClass();
                    Attributes attributes7 = mediaEntity5.getAttributes();
                    if (attributes7 != null && (links = attributes7.getLinks()) != null) {
                        int length3 = links.length;
                        int i21 = i17;
                        while (i21 < length3) {
                            Link link = links[i21];
                            String label = link.getLabel();
                            if (label != null && label.length() != 0) {
                                C10603Y c10603y = new C10603Y();
                                c10603y.m14988p(mediaEntity5.getId());
                                String label2 = link.getLabel();
                                c10603y.m14991t();
                                c10603y.f39417y = label2;
                                c10603y.m14991t();
                                c10603y.f39416x = i18;
                                C2651W2 c2651w2 = new C2651W2(link, c7735m1);
                                c10603y.m14991t();
                                c10603y.f39414k = c2651w2;
                                C0638a c0638a = new C0638a(c7735m1, mediaEntity5);
                                c10603y.m14991t();
                                c10603y.f39415l = c0638a;
                                multiRoomEpoxyController.add(c10603y);
                            }
                            i21++;
                            i16 = i16;
                        }
                    }
                } else {
                    i10 = i16;
                    Attributes attributes8 = mediaEntity5.getAttributes();
                    if (C19981l.m26521c(attributes8 != null ? attributes8.getEditorialElementKind() : null, "345")) {
                        Map<String, Relationship> relationships4 = mediaEntity5.getRelationships();
                        Integer numValueOf2 = (relationships4 == null || (relationship5 = relationships4.get("contents")) == null || (entities4 = relationship5.getEntities()) == null || (mediaEntity3 = (MediaEntity) C10075n.m14363W(i17, entities4)) == null) ? null : Integer.valueOf(mediaEntity3.getContentType());
                        Attributes attributes9 = mediaEntity5.getAttributes();
                        if (attributes9 != null) {
                            attributes9.getLockupStyle();
                        }
                        mediaEntity5.getEditorialTitle();
                        C7735m0 c7735m2 = multiRoomEpoxyController.editorialModel;
                        c7735m2.getClass();
                        C10597V c10597v = new C10597V();
                        c10597v.m14988p("multi-room-shelf-divider");
                        c10597v.m15216O(c7735m2.f26400a.getResources().getDimension(R.dimen.endMargin));
                        c10597v.m15215N(0.0f);
                        multiRoomEpoxyController.add(c10597v);
                        Attributes attributes10 = mediaEntity5.getAttributes();
                        String lockupStyle = attributes10 != null ? attributes10.getLockupStyle() : null;
                        if (lockupStyle != null) {
                            String str = "element:";
                            switch (lockupStyle.hashCode()) {
                                case -1691647196:
                                    mediaEntityArr = entities;
                                    i11 = length2;
                                    i12 = i19;
                                    i13 = 0;
                                    if (lockupStyle.equals("Exclusive+ShortCopy")) {
                                        if (z10) {
                                            C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        } else {
                                            multiRoomEpoxyController.editorialModel.m10223e(mediaEntity5, multiRoomEpoxyController, null);
                                        }
                                    }
                                    break;
                                case -1085510111:
                                    mediaEntityArr = entities;
                                    i11 = length2;
                                    i12 = i19;
                                    i13 = 0;
                                    if (lockupStyle.equals("Default")) {
                                        if (!z10) {
                                            C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, null, 24);
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 1) {
                                            multiRoomEpoxyController.editorialModel.m10224f(mediaEntity5, multiRoomEpoxyController, lockupStyle, null);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 42) || ((numValueOf2 != 0 && numValueOf2.intValue() == 4) || ((numValueOf2 != 0 && numValueOf2.intValue() == 33) || (numValueOf2 != 0 && numValueOf2.intValue() == 27)))) {
                                            multiRoomEpoxyController.editorialModel.m10220a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else {
                                            C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        }
                                    }
                                    break;
                                case -1082579487:
                                    mediaEntityArr = entities;
                                    i11 = length2;
                                    i12 = i19;
                                    i13 = 0;
                                    if (lockupStyle.equals("SmallStack")) {
                                        if (!z10) {
                                            C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 9) || ((numValueOf2 != 0 && numValueOf2.intValue() == 4) || (numValueOf2 != 0 && numValueOf2.intValue() == 3))) {
                                            multiRoomEpoxyController.editorialModel.m10220a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 1) {
                                            multiRoomEpoxyController.editorialModel.m10224f(mediaEntity5, multiRoomEpoxyController, lockupStyle, null);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 14) || (numValueOf2 != 0 && numValueOf2.intValue() == 2)) {
                                            multiRoomEpoxyController.editorialModel.m10220a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else {
                                            C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        }
                                    }
                                    break;
                                case -604381570:
                                    mediaEntityArr = entities;
                                    i11 = length2;
                                    i12 = i19;
                                    i13 = 0;
                                    if (lockupStyle.equals("Exclusive")) {
                                        if (z10) {
                                            relationships3 = mediaEntity5.getRelationships();
                                            if (relationships3 != null || (relationship4 = relationships3.get("contents")) == null || (entities3 = relationship4.getEntities()) == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities3)) == null) {
                                                numValueOf = null;
                                            } else {
                                                numValueOf = Integer.valueOf(mediaEntity2.getContentType());
                                            }
                                            if ((numValueOf == null && numValueOf.intValue() == 2) || ((numValueOf != null && numValueOf.intValue() == 14) || (numValueOf != null && numValueOf.intValue() == 9))) {
                                                C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                            } else {
                                                multiRoomEpoxyController.editorialModel.m10223e(mediaEntity5, multiRoomEpoxyController, null);
                                            }
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 14) {
                                            multiRoomEpoxyController.editorialModel.m10226i(mediaEntity5, multiRoomEpoxyController, lockupStyle);
                                        } else if (numValueOf2 == 0 && numValueOf2.intValue() == 2) {
                                            multiRoomEpoxyController.editorialModel.m10220a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else {
                                            C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        }
                                    }
                                    break;
                                case -535407425:
                                    mediaEntityArr = entities;
                                    i11 = length2;
                                    i12 = i19;
                                    i13 = 0;
                                    if (lockupStyle.equals("Default+Copy")) {
                                        if (!z10) {
                                            C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 9) || ((numValueOf2 != 0 && numValueOf2.intValue() == 14) || ((numValueOf2 != 0 && numValueOf2.intValue() == 42) || ((numValueOf2 != 0 && numValueOf2.intValue() == 2) || ((numValueOf2 != 0 && numValueOf2.intValue() == 4) || (numValueOf2 != 0 && numValueOf2.intValue() == 3)))))) {
                                            multiRoomEpoxyController.editorialModel.m10220a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 1) {
                                            multiRoomEpoxyController.editorialModel.m10224f(mediaEntity5, multiRoomEpoxyController, lockupStyle, null);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 6) || ((numValueOf2 != 0 && numValueOf2.intValue() == 33) || (numValueOf2 != 0 && numValueOf2.intValue() == 27))) {
                                            multiRoomEpoxyController.editorialModel.m10220a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else {
                                            C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        }
                                    }
                                    break;
                                case -4463014:
                                    mediaEntityArr = entities;
                                    i11 = length2;
                                    if (lockupStyle.equals("Spotlight+ShortCopy")) {
                                        if (z10) {
                                            i12 = i19;
                                            i13 = 0;
                                            multiRoomEpoxyController.editorialModel.m10223e(mediaEntity5, multiRoomEpoxyController, lockupStyle);
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 4) {
                                            multiRoomEpoxyController.editorialModel.m10220a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else if ((numValueOf2 == 0 && numValueOf2.intValue() == 33) || ((numValueOf2 != 0 && numValueOf2.intValue() == 27) || ((numValueOf2 != 0 && numValueOf2.intValue() == 9) || ((numValueOf2 != 0 && numValueOf2.intValue() == 42) || ((numValueOf2 != 0 && numValueOf2.intValue() == 6) || ((numValueOf2 != 0 && numValueOf2.intValue() == 1) || (numValueOf2 != 0 && numValueOf2.intValue() == 3))))))) {
                                            i12 = i19;
                                            i13 = 0;
                                            multiRoomEpoxyController.editorialModel.m10225g(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 14) || (numValueOf2 != 0 && numValueOf2.intValue() == 2)) {
                                            C7735m0 c7735m3 = multiRoomEpoxyController.editorialModel;
                                            c7735m3.getClass();
                                            Map<String, Relationship> relationships5 = mediaEntity5.getRelationships();
                                            MediaEntity[] entities5 = (relationships5 == null || (relationship3 = relationships5.get("contents")) == null) ? null : relationship3.getEntities();
                                            ActivityC18198i activityC18198i2 = c7735m3.f26400a;
                                            C11950t0 c11950t0M10219l2 = C7735m0.m10219l(activityC18198i2, mediaEntity5);
                                            c7735m3.m10222d((EditorialElement) mediaEntity5, c11950t0M10219l2, 1, multiRoomEpoxyController);
                                            if (entities5 != null) {
                                                C7723g0 c7723g0 = new C7723g0(c7735m3);
                                                c7723g0.m14988p("element:" + mediaEntity5.getId() + ":carousel");
                                                c7723g0.m14685G((float) 1);
                                                c7723g0.m14690L(c7735m3.f26409j);
                                                int dimensionPixelSize = activityC18198i2.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
                                                int dimensionPixelSize2 = activityC18198i2.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom);
                                                int i22 = c7735m3.f26408i;
                                                int i23 = c7735m3.f26407h;
                                                c7723g0.m14689K(new Carousel.C10380b(i23, dimensionPixelSize, i23, dimensionPixelSize2, i22));
                                                c7723g0.m14683E(mediaEntity5.getId());
                                                c7723g0.m14686H(new C17183j2(5));
                                                c7723g0.m14688J(new C12960X0());
                                                mediaEntity5.getId();
                                                mediaEntity5.getTitle();
                                                ArrayList arrayList2 = new ArrayList();
                                                int length4 = entities5.length;
                                                int i24 = 0;
                                                while (i24 < length4) {
                                                    MediaEntity mediaEntity6 = entities5[i24];
                                                    if (mediaEntity6.getAttributes() != null) {
                                                        String strM15432c = C10746b.c.m15432c(mediaEntity6, lockupStyle);
                                                        c10558e1 = new C10558E1();
                                                        c10558e1.m14988p(str + mediaEntity5.getId() + ":relationship:" + mediaEntity6.getId());
                                                        String artworkBGColor = mediaEntity6.getArtworkBGColor();
                                                        c10558e1.m14991t();
                                                        c10558e1.f38570M = artworkBGColor;
                                                        String imageUrl = mediaEntity6.getImageUrl();
                                                        c10558e1.m14991t();
                                                        c10558e1.f38571Q = imageUrl;
                                                        float imageAspectRatio = mediaEntity6.getImageAspectRatio();
                                                        c10558e1.m14991t();
                                                        c10558e1.f38569L = imageAspectRatio;
                                                        Integer numValueOf3 = Integer.valueOf(c7735m3.f26405f.mo16509b(mediaEntity6.toCollectionItemView(null, false)));
                                                        c10558e1.m14991t();
                                                        c10558e1.f38572T = numValueOf3;
                                                        String title3 = mediaEntity6.getTitle();
                                                        c10558e1.m14991t();
                                                        c10558e1.f38575x = title3;
                                                        String subtitle = mediaEntity6.getSubtitle();
                                                        c10558e1.m14991t();
                                                        c10558e1.f38576y = subtitle;
                                                        c10558e1.m14991t();
                                                        c10558e1.f38568H = strM15432c;
                                                        C7719e0 c7719e0 = new C7719e0(mediaEntity6, c7735m3, c11950t0M10219l2);
                                                        c10558e1.m14991t();
                                                        c10558e1.f38573k = c7719e0;
                                                        C7721f0 c7721f0 = new C7721f0(c7735m3, mediaEntity6);
                                                        c10558e1.m14991t();
                                                        c10558e1.f38574l = c7721f0;
                                                    } else {
                                                        mediaEntity6.getTitle();
                                                        c10558e1 = null;
                                                    }
                                                    if (c10558e1 != null) {
                                                        arrayList2.add(c10558e1);
                                                    }
                                                    i24++;
                                                    str = str;
                                                    entities5 = entities5;
                                                    length4 = length4;
                                                    i19 = i19;
                                                }
                                                i12 = i19;
                                                i13 = 0;
                                                c7723g0.m14684F(arrayList2);
                                                multiRoomEpoxyController.add(c7723g0);
                                            } else {
                                                i12 = i19;
                                                i13 = 0;
                                            }
                                        } else {
                                            C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        }
                                    }
                                    i12 = i19;
                                    i13 = 0;
                                    break;
                                case 2228070:
                                    if (lockupStyle.equals("Grid")) {
                                        if (z10) {
                                            c7735m0 = multiRoomEpoxyController.editorialModel;
                                            c7735m0.getClass();
                                            relationships2 = mediaEntity5.getRelationships();
                                            if (relationships2 != null || (relationship2 = relationships2.get("contents")) == null) {
                                                entities2 = null;
                                            } else {
                                                entities2 = relationship2.getEntities();
                                            }
                                            activityC18198i = c7735m0.f26400a;
                                            c11950t0M10219l = C7735m0.m10219l(activityC18198i, mediaEntity5);
                                            EditorialElement editorialElement = (EditorialElement) mediaEntity5;
                                            i14 = c7735m0.f26401b;
                                            c7735m0.m10222d(editorialElement, c11950t0M10219l, i14, multiRoomEpoxyController);
                                            if (entities2 != null) {
                                                C7713b0 c7713b0 = new C7713b0(c7735m0);
                                                c7713b0.m14988p("element:" + mediaEntity5.getId() + ":carousel");
                                                c7713b0.m14685G((float) i14);
                                                c7713b0.m14690L(c7735m0.f26409j);
                                                int dimensionPixelSize3 = activityC18198i.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
                                                int dimensionPixelSize4 = activityC18198i.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom);
                                                int i25 = c7735m0.f26408i;
                                                int i26 = c7735m0.f26407h;
                                                c7713b0.m14689K(new Carousel.C10380b(i26, dimensionPixelSize3, i26, dimensionPixelSize4, i25));
                                                c7713b0.m14683E(mediaEntity5.getId());
                                                c7713b0.m14686H(new C2452E(2));
                                                c7713b0.m14688J(new C0087m());
                                                mediaEntity5.getId();
                                                mediaEntity5.getTitle();
                                                arrayList = new ArrayList();
                                                length = entities2.length;
                                                i15 = 0;
                                                while (i15 < length) {
                                                    mediaEntity = entities2[i15];
                                                    if (mediaEntity.getAttributes() != null) {
                                                        c10553d1 = new C10553D1();
                                                        c10553d1.m14988p("element:" + mediaEntity5.getId() + ":relationship:" + mediaEntity.getId());
                                                        String artworkBGColor2 = mediaEntity.getArtworkBGColor();
                                                        c10553d1.m14991t();
                                                        c10553d1.f38550M = artworkBGColor2;
                                                        String imageUrl2 = mediaEntity.getImageUrl();
                                                        c10553d1.m14991t();
                                                        c10553d1.f38551Q = imageUrl2;
                                                        float imageAspectRatio2 = mediaEntity.getImageAspectRatio();
                                                        c10553d1.m14991t();
                                                        c10553d1.f38549L = imageAspectRatio2;
                                                        Integer numValueOf4 = Integer.valueOf(c7735m0.f26405f.mo16509b(mediaEntity.toCollectionItemView(null, false)));
                                                        c10553d1.m14991t();
                                                        c10553d1.f38552T = numValueOf4;
                                                        String title4 = mediaEntity.getTitle();
                                                        c10553d1.m14991t();
                                                        c10553d1.f38555x = title4;
                                                        String strM10228k = c7735m0.m10228k(mediaEntity, lockupStyle);
                                                        c10553d1.m14991t();
                                                        c10553d1.f38556y = strM10228k;
                                                        String strM10227j = c7735m0.m10227j(mediaEntity, lockupStyle);
                                                        c10553d1.m14991t();
                                                        c10553d1.f38548H = strM10227j;
                                                        C7698N c7698n = new C7698N(mediaEntity, c7735m0, c11950t0M10219l);
                                                        c10553d1.m14991t();
                                                        c10553d1.f38553k = c7698n;
                                                        C1901b c1901b = new C1901b(mediaEntity, 3, c7735m0);
                                                        c10553d1.m14991t();
                                                        c10553d1.f38554l = c1901b;
                                                    } else {
                                                        mediaEntity.getTitle();
                                                        c10553d1 = null;
                                                    }
                                                    if (c10553d1 != null) {
                                                        arrayList.add(c10553d1);
                                                    }
                                                    i15++;
                                                    entities2 = entities2;
                                                    length = length;
                                                    entities = entities;
                                                    length2 = length2;
                                                }
                                                mediaEntityArr = entities;
                                                i11 = length2;
                                                c7713b0.m14684F(arrayList);
                                                multiRoomEpoxyController.add(c7713b0);
                                            }
                                            i12 = i19;
                                            i13 = 0;
                                            break;
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 6) {
                                            multiRoomEpoxyController.editorialModel.m10225g(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle);
                                        } else if ((numValueOf2 == 0 && numValueOf2.intValue() == 42) || (numValueOf2 != 0 && numValueOf2.intValue() == i10)) {
                                            multiRoomEpoxyController.editorialModel.m10224f(mediaEntity5, multiRoomEpoxyController, lockupStyle, null);
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 4) {
                                            C7735m0 c7735m4 = multiRoomEpoxyController.editorialModel;
                                            c7735m4.getClass();
                                            c7735m4.m10226i(mediaEntity5, multiRoomEpoxyController, lockupStyle);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 14) || (numValueOf2 != 0 && numValueOf2.intValue() == 2)) {
                                            multiRoomEpoxyController.editorialModel.m10220a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 9) {
                                            multiRoomEpoxyController.editorialModel.m10224f(mediaEntity5 instanceof EditorialElement ? (EditorialElement) mediaEntity5 : null, multiRoomEpoxyController, lockupStyle, null);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 3) || ((numValueOf2 != 0 && numValueOf2.intValue() == 33) || (numValueOf2 != 0 && numValueOf2.intValue() == 27))) {
                                            multiRoomEpoxyController.editorialModel.m10220a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else {
                                            C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        }
                                        mediaEntityArr = entities;
                                        i11 = length2;
                                        i12 = i19;
                                        i13 = 0;
                                    }
                                    mediaEntityArr = entities;
                                    i11 = length2;
                                    i12 = i19;
                                    i13 = 0;
                                    break;
                                case 854434316:
                                    if (lockupStyle.equals("Grid+ShortCopy")) {
                                        if (z10) {
                                            c7735m0 = multiRoomEpoxyController.editorialModel;
                                            c7735m0.getClass();
                                            relationships2 = mediaEntity5.getRelationships();
                                            if (relationships2 != null) {
                                                entities2 = null;
                                            } else {
                                                entities2 = null;
                                            }
                                            activityC18198i = c7735m0.f26400a;
                                            c11950t0M10219l = C7735m0.m10219l(activityC18198i, mediaEntity5);
                                            EditorialElement editorialElement2 = (EditorialElement) mediaEntity5;
                                            i14 = c7735m0.f26401b;
                                            c7735m0.m10222d(editorialElement2, c11950t0M10219l, i14, multiRoomEpoxyController);
                                            if (entities2 != null) {
                                                C7713b0 c7713b1 = new C7713b0(c7735m0);
                                                c7713b1.m14988p("element:" + mediaEntity5.getId() + ":carousel");
                                                c7713b1.m14685G((float) i14);
                                                c7713b1.m14690L(c7735m0.f26409j);
                                                int dimensionPixelSize5 = activityC18198i.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
                                                int dimensionPixelSize6 = activityC18198i.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom);
                                                int i27 = c7735m0.f26408i;
                                                int i28 = c7735m0.f26407h;
                                                c7713b1.m14689K(new Carousel.C10380b(i28, dimensionPixelSize5, i28, dimensionPixelSize6, i27));
                                                c7713b1.m14683E(mediaEntity5.getId());
                                                c7713b1.m14686H(new C2452E(2));
                                                c7713b1.m14688J(new C0087m());
                                                mediaEntity5.getId();
                                                mediaEntity5.getTitle();
                                                arrayList = new ArrayList();
                                                length = entities2.length;
                                                i15 = 0;
                                                while (i15 < length) {
                                                    mediaEntity = entities2[i15];
                                                    if (mediaEntity.getAttributes() != null) {
                                                        c10553d1 = new C10553D1();
                                                        c10553d1.m14988p("element:" + mediaEntity5.getId() + ":relationship:" + mediaEntity.getId());
                                                        String artworkBGColor3 = mediaEntity.getArtworkBGColor();
                                                        c10553d1.m14991t();
                                                        c10553d1.f38550M = artworkBGColor3;
                                                        String imageUrl3 = mediaEntity.getImageUrl();
                                                        c10553d1.m14991t();
                                                        c10553d1.f38551Q = imageUrl3;
                                                        float imageAspectRatio3 = mediaEntity.getImageAspectRatio();
                                                        c10553d1.m14991t();
                                                        c10553d1.f38549L = imageAspectRatio3;
                                                        Integer numValueOf5 = Integer.valueOf(c7735m0.f26405f.mo16509b(mediaEntity.toCollectionItemView(null, false)));
                                                        c10553d1.m14991t();
                                                        c10553d1.f38552T = numValueOf5;
                                                        String title5 = mediaEntity.getTitle();
                                                        c10553d1.m14991t();
                                                        c10553d1.f38555x = title5;
                                                        String strM10228k2 = c7735m0.m10228k(mediaEntity, lockupStyle);
                                                        c10553d1.m14991t();
                                                        c10553d1.f38556y = strM10228k2;
                                                        String strM10227j2 = c7735m0.m10227j(mediaEntity, lockupStyle);
                                                        c10553d1.m14991t();
                                                        c10553d1.f38548H = strM10227j2;
                                                        C7698N c7698n2 = new C7698N(mediaEntity, c7735m0, c11950t0M10219l);
                                                        c10553d1.m14991t();
                                                        c10553d1.f38553k = c7698n2;
                                                        C1901b c1901b2 = new C1901b(mediaEntity, 3, c7735m0);
                                                        c10553d1.m14991t();
                                                        c10553d1.f38554l = c1901b2;
                                                    } else {
                                                        mediaEntity.getTitle();
                                                        c10553d1 = null;
                                                    }
                                                    if (c10553d1 != null) {
                                                        arrayList.add(c10553d1);
                                                    }
                                                    i15++;
                                                    entities2 = entities2;
                                                    length = length;
                                                    entities = entities;
                                                    length2 = length2;
                                                }
                                                mediaEntityArr = entities;
                                                i11 = length2;
                                                c7713b1.m14684F(arrayList);
                                                multiRoomEpoxyController.add(c7713b1);
                                            }
                                            i12 = i19;
                                            i13 = 0;
                                            break;
                                        } else {
                                            if (numValueOf2 != 0) {
                                                multiRoomEpoxyController.editorialModel.m10225g(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle);
                                            }
                                            if (numValueOf2 == 0) {
                                                multiRoomEpoxyController.editorialModel.m10224f(mediaEntity5, multiRoomEpoxyController, lockupStyle, null);
                                            } else {
                                                multiRoomEpoxyController.editorialModel.m10224f(mediaEntity5, multiRoomEpoxyController, lockupStyle, null);
                                            }
                                        }
                                        mediaEntityArr = entities;
                                        i11 = length2;
                                        i12 = i19;
                                        i13 = 0;
                                    }
                                    mediaEntityArr = entities;
                                    i11 = length2;
                                    i12 = i19;
                                    i13 = 0;
                                    break;
                                case 1084009780:
                                    if (!lockupStyle.equals("Spotlight")) {
                                        mediaEntityArr = entities;
                                        i11 = length2;
                                        i12 = i19;
                                        i13 = 0;
                                    } else {
                                        mediaEntityArr = entities;
                                        i11 = length2;
                                        if (z10) {
                                            i12 = i19;
                                            i13 = 0;
                                            multiRoomEpoxyController.editorialModel.m10223e(mediaEntity5, multiRoomEpoxyController, lockupStyle);
                                        } else if (numValueOf2 != 0) {
                                            multiRoomEpoxyController.editorialModel.m10220a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                            i12 = i19;
                                            i13 = 0;
                                            break;
                                        } else if (numValueOf2 == 0) {
                                            i12 = i19;
                                            i13 = 0;
                                            multiRoomEpoxyController.editorialModel.m10225g(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle);
                                        } else {
                                            i12 = i19;
                                            i13 = 0;
                                            multiRoomEpoxyController.editorialModel.m10225g(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle);
                                        }
                                    }
                                    break;
                                case 1384221068:
                                    if (!lockupStyle.equals("Spotlight+Copy")) {
                                        mediaEntityArr = entities;
                                        i11 = length2;
                                        i12 = i19;
                                        i13 = 0;
                                    } else {
                                        mediaEntityArr = entities;
                                        i11 = length2;
                                        i12 = i19;
                                        i13 = 0;
                                        if (z10) {
                                            C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        } else {
                                            multiRoomEpoxyController.editorialModel.m10223e(mediaEntity5, multiRoomEpoxyController, null);
                                        }
                                    }
                                    break;
                                case 1694602882:
                                    if (!lockupStyle.equals("Exclusive+Copy")) {
                                        mediaEntityArr = entities;
                                        i11 = length2;
                                        i12 = i19;
                                        i13 = 0;
                                    } else {
                                        mediaEntityArr = entities;
                                        i11 = length2;
                                        i12 = i19;
                                        i13 = 0;
                                        if (z10) {
                                            relationships3 = mediaEntity5.getRelationships();
                                            if (relationships3 != null) {
                                                numValueOf = null;
                                            } else {
                                                numValueOf = null;
                                            }
                                            if (numValueOf == null) {
                                                C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                            } else {
                                                C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                            }
                                        } else if (numValueOf2 != 0) {
                                            multiRoomEpoxyController.editorialModel.m10226i(mediaEntity5, multiRoomEpoxyController, lockupStyle);
                                        } else if (numValueOf2 == 0) {
                                            C7735m0.m10217c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        } else {
                                            multiRoomEpoxyController.editorialModel.m10220a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        }
                                    }
                                    break;
                                default:
                                    mediaEntityArr = entities;
                                    i11 = length2;
                                    i12 = i19;
                                    i13 = 0;
                                    break;
                            }
                        } else {
                            mediaEntityArr = entities;
                            i11 = length2;
                            i12 = i19;
                            i13 = 0;
                            if (z10) {
                                if ((numValueOf2 == 0 || numValueOf2.intValue() != 9) && ((numValueOf2 == 0 || numValueOf2.intValue() != 42) && (numValueOf2 == 0 || numValueOf2.intValue() != 4))) {
                                    if (numValueOf2 == 0 || numValueOf2.intValue() != 3) {
                                        if ((numValueOf2 == 0 || numValueOf2.intValue() != 33) && (numValueOf2 == 0 || numValueOf2.intValue() != 27)) {
                                            if (numValueOf2 != 0 && numValueOf2.intValue() == 1) {
                                                C7735m0 c7735m5 = multiRoomEpoxyController.editorialModel;
                                                Attributes attributes11 = mediaEntity5.getAttributes();
                                                c7735m5.m10224f(mediaEntity5, multiRoomEpoxyController, attributes11 != null ? attributes11.getLockupStyle() : null, multiRoomEpoxyController.recommendationId);
                                            } else {
                                                C7735m0 c7735m6 = multiRoomEpoxyController.editorialModel;
                                                Attributes attributes12 = mediaEntity5.getAttributes();
                                                c7735m6.m10221b(mediaEntity5, multiRoomEpoxyController, i18, attributes12 != null ? attributes12.getLockupStyle() : null, multiRoomEpoxyController.recommendationId);
                                            }
                                        }
                                    }
                                }
                                multiRoomEpoxyController.editorialModel.m10220a(mediaEntity5, multiRoomEpoxyController, i18, null, multiRoomEpoxyController.recommendationId);
                            } else if (numValueOf2 != 0 && numValueOf2.intValue() == 1) {
                                C7735m0 c7735m7 = multiRoomEpoxyController.editorialModel;
                                Attributes attributes13 = mediaEntity5.getAttributes();
                                c7735m7.m10224f(mediaEntity5, multiRoomEpoxyController, attributes13 != null ? attributes13.getLockupStyle() : null, multiRoomEpoxyController.recommendationId);
                            } else {
                                C7735m0 c7735m8 = multiRoomEpoxyController.editorialModel;
                                Attributes attributes14 = mediaEntity5.getAttributes();
                                c7735m8.m10221b(mediaEntity5, multiRoomEpoxyController, i18, attributes14 != null ? attributes14.getLockupStyle() : null, multiRoomEpoxyController.recommendationId);
                            }
                        }
                    } else {
                        mediaEntityArr = entities;
                        i11 = length2;
                        i12 = i19;
                        i13 = i17;
                    }
                    i10 = 1;
                }
                multiRoomEpoxyController = this;
                mediaEntity4 = data;
                i17 = i13;
                i18 = i20;
                i16 = i10;
                entities = mediaEntityArr;
                length2 = i11;
                i19 = i12 + 1;
            }
            i10 = i16;
            mediaEntityArr = entities;
            i11 = length2;
            i12 = i19;
            i13 = i17;
            multiRoomEpoxyController = this;
            mediaEntity4 = data;
            i17 = i13;
            i18 = i20;
            i16 = i10;
            entities = mediaEntityArr;
            length2 = i11;
            i19 = i12 + 1;
        }
    }
}
