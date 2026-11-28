package com.apple.android.music.room;

import J3.E;
import J4.G0;
import J4.W2;
import X8.N;
import X8.b0;
import X8.e0;
import X8.f0;
import X8.g0;
import X8.m0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.C3256c0;
import com.apple.android.music.D1;
import com.apple.android.music.E1;
import com.apple.android.music.InterfaceC3253b0;
import com.apple.android.music.R;
import com.apple.android.music.V;
import com.apple.android.music.Y;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.library3.X0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C4625j2;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/room/MultiRoomEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Le/i;", "context", "", "recommendationId", "Lkotlin/Function0;", "", "onHeaderVisible", "onHeaderInvisible", "<init>", "(Le/i;Ljava/lang/String;Loi/a;Loi/a;)V", "data", "buildModels", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Le/i;", "Ljava/lang/String;", "Loi/a;", "LX8/m0;", "editorialModel", "LX8/m0;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultiRoomEpoxyController extends TypedEpoxyController<MediaEntity> {
    public static final int $stable = 8;
    private static final String TAG = "MultiRoomEpoxyController";
    private final p089e.i context;
    private final m0 editorialModel;
    private final p308oi.a<Unit> onHeaderInvisible;
    private final p308oi.a<Unit> onHeaderVisible;
    private final String recommendationId;

    public /* synthetic */ MultiRoomEpoxyController(p089e.i iVar, String str, p308oi.a aVar, p308oi.a aVar2, int i10, C5263g c5263g) {
        this(iVar, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : aVar, (i10 & 8) != 0 ? null : aVar2);
    }

    private static final Unit buildModels$lambda$1(MultiRoomEpoxyController multiRoomEpoxyController, InterfaceC3253b0 addHeaderBArtwork) {
        kotlin.jvm.internal.l.g(addHeaderBArtwork, "$this$addHeaderBArtwork");
        addHeaderBArtwork.a(new G0(multiRoomEpoxyController, 4));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$1$lambda$0(MultiRoomEpoxyController multiRoomEpoxyController, C3256c0 c3256c0, AbstractC3235l.a aVar, int i10) {
        p308oi.a<Unit> aVar2;
        if (i10 != 0) {
            if (i10 == 1 && (aVar2 = multiRoomEpoxyController.onHeaderInvisible) != null) {
                aVar2.invoke();
                return;
            }
            return;
        }
        p308oi.a<Unit> aVar3 = multiRoomEpoxyController.onHeaderVisible;
        if (aVar3 != null) {
            aVar3.invoke();
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        h hVar = this.editorialModel.f26057g;
        hVar.getClass();
        p054c8.b bVar = hVar.f48634b;
        bVar.c(recyclerView);
        bVar.a(recyclerView);
        hVar.f48633a.add(recyclerView);
        h.a aVar = hVar.f48635c;
        recyclerView.removeOnAttachStateChangeListener(aVar);
        recyclerView.addOnAttachStateChangeListener(aVar);
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33095b0 = true;
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        h hVar = this.editorialModel.f26057g;
        hVar.getClass();
        hVar.f48634b.c(recyclerView);
        hVar.f48633a.remove(recyclerView);
        recyclerView.removeOnAttachStateChangeListener(hVar.f48635c);
    }

    public MultiRoomEpoxyController(p089e.i context, String str, p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2) {
        kotlin.jvm.internal.l.g(context, "context");
        this.context = context;
        this.recommendationId = str;
        this.onHeaderVisible = aVar;
        this.onHeaderInvisible = aVar2;
        this.editorialModel = new m0(context);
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
        m0 m0Var;
        Map<String, Relationship> relationships2;
        MediaEntity[] entities2;
        p089e.i iVar;
        C3492t0 c3492t0L;
        int i14;
        ArrayList arrayList;
        int length;
        int i15;
        MediaEntity mediaEntity;
        D1 d10;
        Relationship relationship2;
        E1 e10;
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
            C3256c0 c3256c0 = new C3256c0();
            c3256c0.p("header_artwork");
            Attributes attributes2 = mediaEntity4.getAttributes();
            String url = (attributes2 == null || (uber = attributes2.getUber()) == null) ? null : uber.getUrl();
            c3256c0.t();
            c3256c0.l = url;
            Attributes attributes3 = mediaEntity4.getAttributes();
            String stringForDisplay = (attributes3 == null || (title2 = attributes3.getTitle()) == null) ? null : title2.getStringForDisplay();
            c3256c0.t();
            c3256c0.f38402y = stringForDisplay;
            c3256c0.t();
            c3256c0.f38401x = true;
            buildModels$lambda$1(multiRoomEpoxyController, c3256c0);
            multiRoomEpoxyController.add(c3256c0);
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
            if (kotlin.jvm.internal.l.c(mediaEntity5.getKind(), "404")) {
                if (i18 == 0) {
                    m0.h(multiRoomEpoxyController.editorialModel, mediaEntity4, multiRoomEpoxyController, 4);
                }
                m0.h(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, 12);
            } else {
                if (kotlin.jvm.internal.l.c(mediaEntity5.getKind(), "405")) {
                    m0 m0Var2 = multiRoomEpoxyController.editorialModel;
                    m0Var2.getClass();
                    Attributes attributes7 = mediaEntity5.getAttributes();
                    if (attributes7 != null && (links = attributes7.getLinks()) != null) {
                        int length3 = links.length;
                        int i21 = i17;
                        while (i21 < length3) {
                            Link link = links[i21];
                            String label = link.getLabel();
                            if (label != null && label.length() != 0) {
                                Y y10 = new Y();
                                y10.p(mediaEntity5.getId());
                                String label2 = link.getLabel();
                                y10.t();
                                y10.f38257y = label2;
                                y10.t();
                                y10.f38256x = i18;
                                W2 w10 = new W2(link, m0Var2);
                                y10.t();
                                y10.f38255k = w10;
                                Cg.a aVar = new Cg.a(m0Var2, mediaEntity5);
                                y10.t();
                                y10.l = aVar;
                                multiRoomEpoxyController.add(y10);
                            }
                            i21++;
                            i16 = i16;
                        }
                    }
                } else {
                    i10 = i16;
                    Attributes attributes8 = mediaEntity5.getAttributes();
                    if (kotlin.jvm.internal.l.c(attributes8 != null ? attributes8.getEditorialElementKind() : null, "345")) {
                        Map<String, Relationship> relationships4 = mediaEntity5.getRelationships();
                        Integer numValueOf2 = (relationships4 == null || (relationship5 = relationships4.get("contents")) == null || (entities4 = relationship5.getEntities()) == null || (mediaEntity3 = (MediaEntity) p042bi.n.W(i17, entities4)) == null) ? null : Integer.valueOf(mediaEntity3.getContentType());
                        Attributes attributes9 = mediaEntity5.getAttributes();
                        if (attributes9 != null) {
                            attributes9.getLockupStyle();
                        }
                        mediaEntity5.getEditorialTitle();
                        m0 m0Var3 = multiRoomEpoxyController.editorialModel;
                        m0Var3.getClass();
                        V v9 = new V();
                        v9.p("multi-room-shelf-divider");
                        v9.O(m0Var3.f26051a.getResources().getDimension(R.dimen.endMargin));
                        v9.N(0.0f);
                        multiRoomEpoxyController.add(v9);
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
                                            m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        } else {
                                            multiRoomEpoxyController.editorialModel.e(mediaEntity5, multiRoomEpoxyController, null);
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
                                            m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, null, 24);
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 1) {
                                            multiRoomEpoxyController.editorialModel.f(mediaEntity5, multiRoomEpoxyController, lockupStyle, null);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 42) || ((numValueOf2 != 0 && numValueOf2.intValue() == 4) || ((numValueOf2 != 0 && numValueOf2.intValue() == 33) || (numValueOf2 != 0 && numValueOf2.intValue() == 27)))) {
                                            multiRoomEpoxyController.editorialModel.a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else {
                                            m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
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
                                            m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 9) || ((numValueOf2 != 0 && numValueOf2.intValue() == 4) || (numValueOf2 != 0 && numValueOf2.intValue() == 3))) {
                                            multiRoomEpoxyController.editorialModel.a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 1) {
                                            multiRoomEpoxyController.editorialModel.f(mediaEntity5, multiRoomEpoxyController, lockupStyle, null);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 14) || (numValueOf2 != 0 && numValueOf2.intValue() == 2)) {
                                            multiRoomEpoxyController.editorialModel.a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else {
                                            m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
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
                                            if (relationships3 != null || (relationship4 = relationships3.get("contents")) == null || (entities3 = relationship4.getEntities()) == null || (mediaEntity2 = (MediaEntity) p042bi.n.S(entities3)) == null) {
                                                numValueOf = null;
                                            } else {
                                                numValueOf = Integer.valueOf(mediaEntity2.getContentType());
                                            }
                                            if ((numValueOf == null && numValueOf.intValue() == 2) || ((numValueOf != null && numValueOf.intValue() == 14) || (numValueOf != null && numValueOf.intValue() == 9))) {
                                                m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                            } else {
                                                multiRoomEpoxyController.editorialModel.e(mediaEntity5, multiRoomEpoxyController, null);
                                            }
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 14) {
                                            multiRoomEpoxyController.editorialModel.i(mediaEntity5, multiRoomEpoxyController, lockupStyle);
                                        } else if (numValueOf2 == 0 && numValueOf2.intValue() == 2) {
                                            multiRoomEpoxyController.editorialModel.a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else {
                                            m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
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
                                            m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 9) || ((numValueOf2 != 0 && numValueOf2.intValue() == 14) || ((numValueOf2 != 0 && numValueOf2.intValue() == 42) || ((numValueOf2 != 0 && numValueOf2.intValue() == 2) || ((numValueOf2 != 0 && numValueOf2.intValue() == 4) || (numValueOf2 != 0 && numValueOf2.intValue() == 3)))))) {
                                            multiRoomEpoxyController.editorialModel.a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 1) {
                                            multiRoomEpoxyController.editorialModel.f(mediaEntity5, multiRoomEpoxyController, lockupStyle, null);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 6) || ((numValueOf2 != 0 && numValueOf2.intValue() == 33) || (numValueOf2 != 0 && numValueOf2.intValue() == 27))) {
                                            multiRoomEpoxyController.editorialModel.a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else {
                                            m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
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
                                            multiRoomEpoxyController.editorialModel.e(mediaEntity5, multiRoomEpoxyController, lockupStyle);
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 4) {
                                            multiRoomEpoxyController.editorialModel.a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else if ((numValueOf2 == 0 && numValueOf2.intValue() == 33) || ((numValueOf2 != 0 && numValueOf2.intValue() == 27) || ((numValueOf2 != 0 && numValueOf2.intValue() == 9) || ((numValueOf2 != 0 && numValueOf2.intValue() == 42) || ((numValueOf2 != 0 && numValueOf2.intValue() == 6) || ((numValueOf2 != 0 && numValueOf2.intValue() == 1) || (numValueOf2 != 0 && numValueOf2.intValue() == 3))))))) {
                                            i12 = i19;
                                            i13 = 0;
                                            multiRoomEpoxyController.editorialModel.g(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 14) || (numValueOf2 != 0 && numValueOf2.intValue() == 2)) {
                                            m0 m0Var4 = multiRoomEpoxyController.editorialModel;
                                            m0Var4.getClass();
                                            Map<String, Relationship> relationships5 = mediaEntity5.getRelationships();
                                            MediaEntity[] entities5 = (relationships5 == null || (relationship3 = relationships5.get("contents")) == null) ? null : relationship3.getEntities();
                                            p089e.i iVar2 = m0Var4.f26051a;
                                            C3492t0 c3492t0L2 = m0.l(iVar2, mediaEntity5);
                                            m0Var4.d((EditorialElement) mediaEntity5, c3492t0L2, 1, multiRoomEpoxyController);
                                            if (entities5 != null) {
                                                g0 g0Var = new g0(m0Var4);
                                                g0Var.p("element:" + mediaEntity5.getId() + ":carousel");
                                                g0Var.G((float) 1);
                                                g0Var.L(m0Var4.f26060j);
                                                int dimensionPixelSize = iVar2.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
                                                int dimensionPixelSize2 = iVar2.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom);
                                                int i22 = m0Var4.f26059i;
                                                int i23 = m0Var4.f26058h;
                                                g0Var.K(new Carousel.b(i23, dimensionPixelSize, i23, dimensionPixelSize2, i22));
                                                g0Var.E(mediaEntity5.getId());
                                                g0Var.H(new C4625j2(5));
                                                g0Var.J(new X0());
                                                mediaEntity5.getId();
                                                mediaEntity5.getTitle();
                                                ArrayList arrayList2 = new ArrayList();
                                                int length4 = entities5.length;
                                                int i24 = 0;
                                                while (i24 < length4) {
                                                    MediaEntity mediaEntity6 = entities5[i24];
                                                    if (mediaEntity6.getAttributes() != null) {
                                                        String strC = com.apple.android.music.collection.mediaapi.controller.b.c.c(mediaEntity6, lockupStyle);
                                                        e10 = new E1();
                                                        e10.p(str + mediaEntity5.getId() + ":relationship:" + mediaEntity6.getId());
                                                        String artworkBGColor = mediaEntity6.getArtworkBGColor();
                                                        e10.t();
                                                        e10.f37966M = artworkBGColor;
                                                        String imageUrl = mediaEntity6.getImageUrl();
                                                        e10.t();
                                                        e10.f37967Q = imageUrl;
                                                        float imageAspectRatio = mediaEntity6.getImageAspectRatio();
                                                        e10.t();
                                                        e10.f37965L = imageAspectRatio;
                                                        Integer numValueOf3 = Integer.valueOf(m0Var4.f26056f.b(mediaEntity6.toCollectionItemView(null, false)));
                                                        e10.t();
                                                        e10.f37968T = numValueOf3;
                                                        String title3 = mediaEntity6.getTitle();
                                                        e10.t();
                                                        e10.f37970x = title3;
                                                        String subtitle = mediaEntity6.getSubtitle();
                                                        e10.t();
                                                        e10.f37971y = subtitle;
                                                        e10.t();
                                                        e10.f37964H = strC;
                                                        e0 e0Var = new e0(mediaEntity6, m0Var4, c3492t0L2);
                                                        e10.t();
                                                        e10.f37969k = e0Var;
                                                        f0 f0Var = new f0(m0Var4, mediaEntity6);
                                                        e10.t();
                                                        e10.l = f0Var;
                                                    } else {
                                                        mediaEntity6.getTitle();
                                                        e10 = null;
                                                    }
                                                    if (e10 != null) {
                                                        arrayList2.add(e10);
                                                    }
                                                    i24++;
                                                    str = str;
                                                    entities5 = entities5;
                                                    length4 = length4;
                                                    i19 = i19;
                                                }
                                                i12 = i19;
                                                i13 = 0;
                                                g0Var.F(arrayList2);
                                                multiRoomEpoxyController.add(g0Var);
                                            } else {
                                                i12 = i19;
                                                i13 = 0;
                                            }
                                        } else {
                                            m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        }
                                    }
                                    i12 = i19;
                                    i13 = 0;
                                    break;
                                case 2228070:
                                    if (lockupStyle.equals("Grid")) {
                                        if (z10) {
                                            m0Var = multiRoomEpoxyController.editorialModel;
                                            m0Var.getClass();
                                            relationships2 = mediaEntity5.getRelationships();
                                            if (relationships2 != null || (relationship2 = relationships2.get("contents")) == null) {
                                                entities2 = null;
                                            } else {
                                                entities2 = relationship2.getEntities();
                                            }
                                            iVar = m0Var.f26051a;
                                            c3492t0L = m0.l(iVar, mediaEntity5);
                                            EditorialElement editorialElement = (EditorialElement) mediaEntity5;
                                            i14 = m0Var.f26052b;
                                            m0Var.d(editorialElement, c3492t0L, i14, multiRoomEpoxyController);
                                            if (entities2 != null) {
                                                b0 b0Var = new b0(m0Var);
                                                b0Var.p("element:" + mediaEntity5.getId() + ":carousel");
                                                b0Var.G((float) i14);
                                                b0Var.L(m0Var.f26060j);
                                                int dimensionPixelSize3 = iVar.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
                                                int dimensionPixelSize4 = iVar.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom);
                                                int i25 = m0Var.f26059i;
                                                int i26 = m0Var.f26058h;
                                                b0Var.K(new Carousel.b(i26, dimensionPixelSize3, i26, dimensionPixelSize4, i25));
                                                b0Var.E(mediaEntity5.getId());
                                                b0Var.H(new E(2));
                                                b0Var.J(new A6.m());
                                                mediaEntity5.getId();
                                                mediaEntity5.getTitle();
                                                arrayList = new ArrayList();
                                                length = entities2.length;
                                                i15 = 0;
                                                while (i15 < length) {
                                                    mediaEntity = entities2[i15];
                                                    if (mediaEntity.getAttributes() != null) {
                                                        d10 = new D1();
                                                        d10.p("element:" + mediaEntity5.getId() + ":relationship:" + mediaEntity.getId());
                                                        String artworkBGColor2 = mediaEntity.getArtworkBGColor();
                                                        d10.t();
                                                        d10.f37948M = artworkBGColor2;
                                                        String imageUrl2 = mediaEntity.getImageUrl();
                                                        d10.t();
                                                        d10.f37949Q = imageUrl2;
                                                        float imageAspectRatio2 = mediaEntity.getImageAspectRatio();
                                                        d10.t();
                                                        d10.f37947L = imageAspectRatio2;
                                                        Integer numValueOf4 = Integer.valueOf(m0Var.f26056f.b(mediaEntity.toCollectionItemView(null, false)));
                                                        d10.t();
                                                        d10.f37950T = numValueOf4;
                                                        String title4 = mediaEntity.getTitle();
                                                        d10.t();
                                                        d10.f37952x = title4;
                                                        String strK = m0Var.k(mediaEntity, lockupStyle);
                                                        d10.t();
                                                        d10.f37953y = strK;
                                                        String strJ = m0Var.j(mediaEntity, lockupStyle);
                                                        d10.t();
                                                        d10.f37946H = strJ;
                                                        N n10 = new N(mediaEntity, m0Var, c3492t0L);
                                                        d10.t();
                                                        d10.f37951k = n10;
                                                        H6.b bVar = new H6.b(mediaEntity, 3, m0Var);
                                                        d10.t();
                                                        d10.l = bVar;
                                                    } else {
                                                        mediaEntity.getTitle();
                                                        d10 = null;
                                                    }
                                                    if (d10 != null) {
                                                        arrayList.add(d10);
                                                    }
                                                    i15++;
                                                    entities2 = entities2;
                                                    length = length;
                                                    entities = entities;
                                                    length2 = length2;
                                                }
                                                mediaEntityArr = entities;
                                                i11 = length2;
                                                b0Var.F(arrayList);
                                                multiRoomEpoxyController.add(b0Var);
                                            }
                                            i12 = i19;
                                            i13 = 0;
                                            break;
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 6) {
                                            multiRoomEpoxyController.editorialModel.g(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle);
                                        } else if ((numValueOf2 == 0 && numValueOf2.intValue() == 42) || (numValueOf2 != 0 && numValueOf2.intValue() == i10)) {
                                            multiRoomEpoxyController.editorialModel.f(mediaEntity5, multiRoomEpoxyController, lockupStyle, null);
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 4) {
                                            m0 m0Var5 = multiRoomEpoxyController.editorialModel;
                                            m0Var5.getClass();
                                            m0Var5.i(mediaEntity5, multiRoomEpoxyController, lockupStyle);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 14) || (numValueOf2 != 0 && numValueOf2.intValue() == 2)) {
                                            multiRoomEpoxyController.editorialModel.a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else if (numValueOf2 != 0 && numValueOf2.intValue() == 9) {
                                            multiRoomEpoxyController.editorialModel.f(mediaEntity5 instanceof EditorialElement ? (EditorialElement) mediaEntity5 : null, multiRoomEpoxyController, lockupStyle, null);
                                        } else if ((numValueOf2 != 0 && numValueOf2.intValue() == 3) || ((numValueOf2 != 0 && numValueOf2.intValue() == 33) || (numValueOf2 != 0 && numValueOf2.intValue() == 27))) {
                                            multiRoomEpoxyController.editorialModel.a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                        } else {
                                            m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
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
                                            m0Var = multiRoomEpoxyController.editorialModel;
                                            m0Var.getClass();
                                            relationships2 = mediaEntity5.getRelationships();
                                            if (relationships2 != null) {
                                                entities2 = null;
                                            } else {
                                                entities2 = null;
                                            }
                                            iVar = m0Var.f26051a;
                                            c3492t0L = m0.l(iVar, mediaEntity5);
                                            EditorialElement editorialElement2 = (EditorialElement) mediaEntity5;
                                            i14 = m0Var.f26052b;
                                            m0Var.d(editorialElement2, c3492t0L, i14, multiRoomEpoxyController);
                                            if (entities2 != null) {
                                                b0 b0Var2 = new b0(m0Var);
                                                b0Var2.p("element:" + mediaEntity5.getId() + ":carousel");
                                                b0Var2.G((float) i14);
                                                b0Var2.L(m0Var.f26060j);
                                                int dimensionPixelSize5 = iVar.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
                                                int dimensionPixelSize6 = iVar.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom);
                                                int i27 = m0Var.f26059i;
                                                int i28 = m0Var.f26058h;
                                                b0Var2.K(new Carousel.b(i28, dimensionPixelSize5, i28, dimensionPixelSize6, i27));
                                                b0Var2.E(mediaEntity5.getId());
                                                b0Var2.H(new E(2));
                                                b0Var2.J(new A6.m());
                                                mediaEntity5.getId();
                                                mediaEntity5.getTitle();
                                                arrayList = new ArrayList();
                                                length = entities2.length;
                                                i15 = 0;
                                                while (i15 < length) {
                                                    mediaEntity = entities2[i15];
                                                    if (mediaEntity.getAttributes() != null) {
                                                        d10 = new D1();
                                                        d10.p("element:" + mediaEntity5.getId() + ":relationship:" + mediaEntity.getId());
                                                        String artworkBGColor3 = mediaEntity.getArtworkBGColor();
                                                        d10.t();
                                                        d10.f37948M = artworkBGColor3;
                                                        String imageUrl3 = mediaEntity.getImageUrl();
                                                        d10.t();
                                                        d10.f37949Q = imageUrl3;
                                                        float imageAspectRatio3 = mediaEntity.getImageAspectRatio();
                                                        d10.t();
                                                        d10.f37947L = imageAspectRatio3;
                                                        Integer numValueOf5 = Integer.valueOf(m0Var.f26056f.b(mediaEntity.toCollectionItemView(null, false)));
                                                        d10.t();
                                                        d10.f37950T = numValueOf5;
                                                        String title5 = mediaEntity.getTitle();
                                                        d10.t();
                                                        d10.f37952x = title5;
                                                        String strK2 = m0Var.k(mediaEntity, lockupStyle);
                                                        d10.t();
                                                        d10.f37953y = strK2;
                                                        String strJ2 = m0Var.j(mediaEntity, lockupStyle);
                                                        d10.t();
                                                        d10.f37946H = strJ2;
                                                        N n11 = new N(mediaEntity, m0Var, c3492t0L);
                                                        d10.t();
                                                        d10.f37951k = n11;
                                                        H6.b bVar2 = new H6.b(mediaEntity, 3, m0Var);
                                                        d10.t();
                                                        d10.l = bVar2;
                                                    } else {
                                                        mediaEntity.getTitle();
                                                        d10 = null;
                                                    }
                                                    if (d10 != null) {
                                                        arrayList.add(d10);
                                                    }
                                                    i15++;
                                                    entities2 = entities2;
                                                    length = length;
                                                    entities = entities;
                                                    length2 = length2;
                                                }
                                                mediaEntityArr = entities;
                                                i11 = length2;
                                                b0Var2.F(arrayList);
                                                multiRoomEpoxyController.add(b0Var2);
                                            }
                                            i12 = i19;
                                            i13 = 0;
                                            break;
                                        } else {
                                            if (numValueOf2 != 0) {
                                                multiRoomEpoxyController.editorialModel.g(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle);
                                            }
                                            if (numValueOf2 == 0) {
                                                multiRoomEpoxyController.editorialModel.f(mediaEntity5, multiRoomEpoxyController, lockupStyle, null);
                                            } else {
                                                multiRoomEpoxyController.editorialModel.f(mediaEntity5, multiRoomEpoxyController, lockupStyle, null);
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
                                            multiRoomEpoxyController.editorialModel.e(mediaEntity5, multiRoomEpoxyController, lockupStyle);
                                        } else if (numValueOf2 != 0) {
                                            multiRoomEpoxyController.editorialModel.a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
                                            i12 = i19;
                                            i13 = 0;
                                            break;
                                        } else if (numValueOf2 == 0) {
                                            i12 = i19;
                                            i13 = 0;
                                            multiRoomEpoxyController.editorialModel.g(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle);
                                        } else {
                                            i12 = i19;
                                            i13 = 0;
                                            multiRoomEpoxyController.editorialModel.g(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle);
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
                                            m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        } else {
                                            multiRoomEpoxyController.editorialModel.e(mediaEntity5, multiRoomEpoxyController, null);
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
                                                m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                            } else {
                                                m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                            }
                                        } else if (numValueOf2 != 0) {
                                            multiRoomEpoxyController.editorialModel.i(mediaEntity5, multiRoomEpoxyController, lockupStyle);
                                        } else if (numValueOf2 == 0) {
                                            m0.c(multiRoomEpoxyController.editorialModel, mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, 16);
                                        } else {
                                            multiRoomEpoxyController.editorialModel.a(mediaEntity5, multiRoomEpoxyController, i18, lockupStyle, null);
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
                                                m0 m0Var6 = multiRoomEpoxyController.editorialModel;
                                                Attributes attributes11 = mediaEntity5.getAttributes();
                                                m0Var6.f(mediaEntity5, multiRoomEpoxyController, attributes11 != null ? attributes11.getLockupStyle() : null, multiRoomEpoxyController.recommendationId);
                                            } else {
                                                m0 m0Var7 = multiRoomEpoxyController.editorialModel;
                                                Attributes attributes12 = mediaEntity5.getAttributes();
                                                m0Var7.b(mediaEntity5, multiRoomEpoxyController, i18, attributes12 != null ? attributes12.getLockupStyle() : null, multiRoomEpoxyController.recommendationId);
                                            }
                                        }
                                    }
                                }
                                multiRoomEpoxyController.editorialModel.a(mediaEntity5, multiRoomEpoxyController, i18, null, multiRoomEpoxyController.recommendationId);
                            } else if (numValueOf2 != 0 && numValueOf2.intValue() == 1) {
                                m0 m0Var8 = multiRoomEpoxyController.editorialModel;
                                Attributes attributes13 = mediaEntity5.getAttributes();
                                m0Var8.f(mediaEntity5, multiRoomEpoxyController, attributes13 != null ? attributes13.getLockupStyle() : null, multiRoomEpoxyController.recommendationId);
                            } else {
                                m0 m0Var9 = multiRoomEpoxyController.editorialModel;
                                Attributes attributes14 = mediaEntity5.getAttributes();
                                m0Var9.b(mediaEntity5, multiRoomEpoxyController, i18, attributes14 != null ? attributes14.getLockupStyle() : null, multiRoomEpoxyController.recommendationId);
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
