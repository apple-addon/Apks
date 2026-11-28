package X8;

import C3.C0984b;
import J4.Q0;
import J4.T1;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.Carousel;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.F1;
import com.apple.android.music.G1;
import com.apple.android.music.K0;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.room.MultiRoomEpoxyController;
import com.apple.android.music.s1;
import com.apple.android.music.t1;
import com.apple.android.music.v1;
import com.apple.android.music.x1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import p338q8.AbstractC6219ye;
import p338q8.Ge;
import p338q8.Me;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f26050k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p089e.i f26051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f26055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final W2 f26056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.apple.android.music.room.h f26057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f26058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f26059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f26060j;

    public m0(p089e.i mCtx) {
        kotlin.jvm.internal.l.g(mCtx, "mCtx");
        this.f26051a = mCtx;
        this.f26052b = mCtx.getResources().getInteger(R.integer.grid_a_column_count);
        this.f26053c = mCtx.getResources().getInteger(R.integer.grid_b_column_count);
        this.f26054d = mCtx.getResources().getInteger(R.integer.grid_c_column_count);
        this.f26055e = 2;
        this.f26056f = new W2();
        this.f26057g = new com.apple.android.music.room.h();
        this.f26058h = mCtx.getResources().getDimensionPixelSize(R.dimen.endMargin);
        this.f26059i = mCtx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_item_spacing_gutter);
        this.f26060j = mCtx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
    }

    public static /* synthetic */ void c(m0 m0Var, MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, int i10, String str, int i11) {
        if ((i11 & 8) != 0) {
            str = null;
        }
        m0Var.b(mediaEntity, multiRoomEpoxyController, i10, str, null);
    }

    public static void h(m0 m0Var, MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, int i10) {
        Description description;
        Description description2;
        boolean z10 = (i10 & 8) == 0;
        m0Var.getClass();
        Attributes attributes = mediaEntity.getAttributes();
        String standard = null;
        String standard2 = (attributes == null || (description2 = attributes.getDescription()) == null) ? null : description2.getStandard();
        if (z10) {
            Attributes attributes2 = mediaEntity.getAttributes();
            if (attributes2 == null || (description = attributes2.getDescription()) == null) {
                standard2 = null;
            } else {
                standard2 = null;
                standard = description.getStandard();
            }
        }
        if ((standard2 == null || standard2.length() == 0) && (standard == null || standard.length() == 0)) {
            return;
        }
        K0 k10 = new K0();
        k10.p(mediaEntity.getId());
        k10.t();
        k10.l = standard2;
        k10.t();
        k10.f38048x = standard;
        k10.t();
        G4.A a10 = new G4.A(m0Var, mediaEntity);
        k10.t();
        k10.f38047k = a10;
        multiRoomEpoxyController.add(k10);
    }

    public static C3492t0 l(Context ctx, MediaEntity mediaEntity) {
        kotlin.jvm.internal.l.g(ctx, "ctx");
        C3492t0 c3492t0 = new C3492t0(ctx, null);
        c3492t0.f41771W = mediaEntity;
        return c3492t0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x009e, code lost:
    
        r12 = r8.getResources().getInteger(com.apple.android.music.R.integer.grid_a_column_count);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.apple.android.music.mediaapi.models.MediaEntity r23, com.apple.android.music.room.MultiRoomEpoxyController r24, int r25, java.lang.String r26, java.lang.String r27) {
        /*
            Method dump skipped, instruction units count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X8.m0.a(com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.room.MultiRoomEpoxyController, int, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
    public final void b(MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, final int i10, String str, final String str2) {
        v1 v1Var;
        EditorialNotes editorialNotes;
        MediaEntity mediaEntity2;
        Relationship relationship;
        final EditorialElement editorialElement = (EditorialElement) mediaEntity;
        Map<String, Relationship> relationships = editorialElement.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship = relationships.get("contents")) == null) ? null : relationship.getEntities();
        Integer numValueOf = (entities == null || (mediaEntity2 = (MediaEntity) p042bi.n.S(entities)) == null) ? null : Integer.valueOf(mediaEntity2.getContentType());
        p089e.i iVar = this.f26051a;
        boolean z10 = iVar.getResources().getBoolean(R.bool.is_tablet);
        int integer = this.f26054d;
        if (numValueOf != null && numValueOf.intValue() == 6) {
            if (z10 && str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1082579487) {
                    if (iHashCode == -4463014 ? str.equals("Spotlight+ShortCopy") : iHashCode == 1084009780 && str.equals("Spotlight")) {
                        integer = iVar.getResources().getInteger(R.integer.expanded_swoosh_columns_two);
                    }
                } else if (str.equals("SmallStack")) {
                    integer = 1;
                }
            }
        } else if ((numValueOf == null || numValueOf.intValue() != 11) && ((numValueOf == null || numValueOf.intValue() != 12) && (numValueOf == null || numValueOf.intValue() != 33))) {
            int i11 = this.f26053c;
            if (numValueOf != null && numValueOf.intValue() == 14) {
                if (z10) {
                    integer = i11;
                } else if (kotlin.jvm.internal.l.c(str, "Exclusive") || kotlin.jvm.internal.l.c(str, "Exclusive+Copy")) {
                    integer = 1;
                } else {
                    integer = this.f26055e;
                }
            } else if (numValueOf != null && numValueOf.intValue() == 2 ? kotlin.jvm.internal.l.c(str, "Exclusive") || kotlin.jvm.internal.l.c(str, "Exclusive+Copy") : numValueOf != null && numValueOf.intValue() == 9 && (kotlin.jvm.internal.l.c(str, "Exclusive+Copy") || kotlin.jvm.internal.l.c(str, "Exclusive"))) {
                integer = 1;
            } else {
                integer = i11;
            }
        }
        final C3492t0 c3492t0L = l(iVar, editorialElement);
        d(editorialElement, c3492t0L, integer, multiRoomEpoxyController);
        if (entities != null) {
            p054c8.a aVar = new p054c8.a();
            aVar.p("element:" + editorialElement.getId() + ":carousel");
            aVar.G((float) integer);
            aVar.L(this.f26060j);
            int dimensionPixelSize = iVar.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
            int dimensionPixelSize2 = iVar.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom);
            int i12 = this.f26059i;
            int i13 = this.f26058h;
            aVar.K(new Carousel.b(i13, dimensionPixelSize, i13, dimensionPixelSize2, i12));
            aVar.E(editorialElement.getId());
            editorialElement.getId();
            editorialElement.getTitle();
            aVar.H(new com.airbnb.epoxy.b0() { // from class: X8.x
                @Override // com.airbnb.epoxy.b0
                public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i14) {
                    com.apple.android.music.room.h hVar = this.f26088a.f26057g;
                    EditorialElement editorialElement2 = editorialElement;
                    hVar.getClass();
                    com.apple.android.music.room.h.a(editorialElement2, i10);
                }
            });
            aVar.J(new T1(this, editorialElement, i10));
            ArrayList arrayList = new ArrayList();
            int length = entities.length;
            int i14 = 0;
            while (i14 < length) {
                final MediaEntity mediaEntity3 = entities[i14];
                if (mediaEntity3.getAttributes() != null) {
                    String strJ = j(mediaEntity3, str);
                    mediaEntity3.getContentType();
                    Attributes attributes = mediaEntity3.getAttributes();
                    if (attributes != null && (editorialNotes = attributes.getEditorialNotes()) != null) {
                        editorialNotes.getShort();
                    }
                    v1Var = new v1();
                    v1Var.p("element:" + editorialElement.getId() + ":relationship:" + mediaEntity3.getId());
                    String artworkBGColor = mediaEntity3.getArtworkBGColor();
                    v1Var.t();
                    v1Var.f51508H = artworkBGColor;
                    Integer numValueOf2 = Integer.valueOf(mediaEntity3.getContentType());
                    v1Var.t();
                    v1Var.f51514V = numValueOf2;
                    EnumC3607i0 enumC3607i0A = EnumC3607i0.a(mediaEntity3);
                    v1Var.t();
                    v1Var.f51510M = enumC3607i0A;
                    String imageUrl = mediaEntity3.getImageUrl();
                    v1Var.t();
                    v1Var.f51525y = imageUrl;
                    float imageAspectRatio = mediaEntity3.getImageAspectRatio();
                    v1Var.t();
                    v1Var.f51515W = imageAspectRatio;
                    Integer numValueOf3 = Integer.valueOf(this.f26056f.b(mediaEntity3.toCollectionItemView(null, false)));
                    v1Var.t();
                    v1Var.f51509L = numValueOf3;
                    String title = mediaEntity3.getTitle();
                    v1Var.t();
                    v1Var.f51511Q = title;
                    String strK = k(mediaEntity3, str);
                    v1Var.t();
                    v1Var.f51512T = strK;
                    v1Var.t();
                    v1Var.f51513U = strJ;
                    boolean zIsExplicit = mediaEntity3.isExplicit();
                    v1Var.t();
                    v1Var.f51517Y = zIsExplicit;
                    boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity3);
                    v1Var.t();
                    v1Var.f51518Z = zG;
                    com.airbnb.epoxy.b0<v1, AbstractC3235l.a> b0Var = new com.airbnb.epoxy.b0() { // from class: X8.L
                        @Override // com.airbnb.epoxy.b0
                        public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, final int i15) {
                            AbstractC3235l.a aVar2 = (AbstractC3235l.a) obj;
                            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                            Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
                            if (me2 != null) {
                                final C3492t0 c3492t0 = c3492t0L;
                                final MediaEntity mediaEntity4 = mediaEntity3;
                                final String str3 = str2;
                                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X8.z
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        Bundle bundleB = A.b.b(view);
                                        bundleB.putString(MediaEntity.KEY_RECOMMENDATION_ID, str3);
                                        Unit unit = Unit.f62964a;
                                        c3492t0.j(mediaEntity4, view, i15, bundleB);
                                    }
                                };
                                ConstraintLayout constraintLayout = me2.f70586c0;
                                constraintLayout.setOnClickListener(onClickListener);
                                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.A
                                    @Override // android.view.View.OnLongClickListener
                                    public final boolean onLongClick(View view) {
                                        kotlin.jvm.internal.l.d(view);
                                        return c3492t0.q(mediaEntity4, view, i15, null);
                                    }
                                });
                                com.apple.android.music.metrics.c.c(mediaEntity4, me2.f30564d, i15, "ShelfItem", mediaEntity4.getId(), null, 96);
                                this.getClass();
                                me2.f30564d.setTag(R.id.metrics_position_index, Integer.valueOf(i15));
                            }
                        }
                    };
                    v1Var.t();
                    v1Var.f51523k = b0Var;
                    com.airbnb.epoxy.i0<v1, AbstractC3235l.a> i0Var = new com.airbnb.epoxy.i0(this) { // from class: X8.M

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ m0 f25933b;

                        {
                            this.f25933b = this;
                        }

                        @Override // com.airbnb.epoxy.i0
                        public final void g(AbstractC3245w abstractC3245w, Object obj, int i15) {
                            AbstractC3235l.a aVar2 = (AbstractC3235l.a) obj;
                            if (i15 == 0) {
                                ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
                                Me me2 = viewDataBinding instanceof Me ? (Me) viewDataBinding : null;
                                if (me2 != null) {
                                    Object tag = me2.f30564d.getTag(R.id.metrics_position_index);
                                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                                    int iIntValue = num != null ? num.intValue() : -1;
                                    MediaEntity mediaEntity4 = mediaEntity3;
                                    com.apple.android.music.metrics.c.c(mediaEntity4, me2.f30564d, iIntValue, "ShelfItem", mediaEntity4.getId(), null, 96);
                                    this.f25933b.getClass();
                                }
                            }
                        }
                    };
                    v1Var.t();
                    v1Var.f51524x = i0Var;
                } else {
                    mediaEntity3.getTitle();
                    v1Var = null;
                }
                if (v1Var != null) {
                    arrayList.add(v1Var);
                }
                i14++;
                entities = entities;
                editorialElement = editorialElement;
            }
            aVar.F(arrayList);
            multiRoomEpoxyController.add(aVar);
        }
    }

    public final void d(EditorialElement editorialElement, C3492t0 c3492t0, int i10, com.airbnb.epoxy.r rVar) {
        Title title;
        Relationship relationship;
        MediaEntity[] entities;
        Relationship relationship2;
        Map<String, Relationship> relationships = editorialElement.getRelationships();
        String stringForDisplay = null;
        MediaEntity[] entities2 = (relationships == null || (relationship2 = relationships.get("contents")) == null) ? null : relationship2.getEntities();
        Map<String, Relationship> relationships2 = editorialElement.getRelationships();
        boolean z10 = (((relationships2 == null || (relationship = relationships2.get(EditorialElement.Relationship.ROOM)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities)) == null || entities2 == null || entities2.length == 0 || entities2.length <= i10) ? false : true;
        p020ai.t tVar = p223ka.d.f62653a;
        W2 w10 = this.f26056f;
        Attributes attributes = editorialElement.getAttributes();
        if (attributes != null && (title = attributes.getTitle()) != null) {
            stringForDisplay = title.getStringForDisplay();
        }
        ka.d.a.a(rVar, this.f26051a, w10, editorialElement, null, c3492t0, stringForDisplay, Boolean.valueOf(z10), true);
    }

    public final void e(MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, String str) {
        Relationship relationship;
        boolean z10 = true;
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship = relationships.get("contents")) == null) ? null : relationship.getEntities();
        if ((entities != null ? entities.length : 0) < 1) {
            return;
        }
        p089e.i iVar = this.f26051a;
        final C3492t0 c3492t0L = l(iVar, mediaEntity);
        d((EditorialElement) mediaEntity, c3492t0L, this.f26052b, multiRoomEpoxyController);
        if (entities != null) {
            int length = entities.length;
            int i10 = 0;
            while (i10 < length) {
                final MediaEntity mediaEntity2 = entities[i10];
                if (mediaEntity2.getAttributes() != null) {
                    String strJ = j(mediaEntity2, str);
                    k(mediaEntity2, str);
                    mediaEntity2.getContentType();
                    t1 t1Var = new t1();
                    t1Var.p("element:" + mediaEntity2.getId() + ":relationship:" + mediaEntity2.getId());
                    String artworkBGColor = mediaEntity2.getArtworkBGColor();
                    t1Var.t();
                    t1Var.f50611y = artworkBGColor;
                    Integer numValueOf = Integer.valueOf(mediaEntity2.getContentType());
                    t1Var.t();
                    t1Var.f50603U = numValueOf;
                    EnumC3607i0 enumC3607i0A = EnumC3607i0.a(mediaEntity2);
                    t1Var.t();
                    t1Var.f50599L = enumC3607i0A;
                    String imageUrl = mediaEntity2.getImageUrl();
                    t1Var.t();
                    t1Var.f50610x = imageUrl;
                    float imageAspectRatio = mediaEntity2.getImageAspectRatio();
                    t1Var.t();
                    t1Var.f50604V = imageAspectRatio;
                    Float fValueOf = Float.valueOf(iVar.getResources().getDimension(R.dimen.default_padding));
                    t1Var.t();
                    t1Var.f50608Z = fValueOf;
                    Integer numValueOf2 = Integer.valueOf(this.f26056f.b(mediaEntity2.toCollectionItemView(null, false)));
                    t1Var.t();
                    t1Var.f50598H = numValueOf2;
                    String title = mediaEntity2.getTitle();
                    t1Var.t();
                    t1Var.f50600M = title;
                    String strK = k(mediaEntity2, str);
                    t1Var.t();
                    t1Var.f50601Q = strK;
                    t1Var.t();
                    t1Var.f50602T = strJ;
                    boolean zIsExplicit = mediaEntity2.isExplicit();
                    t1Var.t();
                    t1Var.f50606X = zIsExplicit;
                    boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity2);
                    t1Var.t();
                    t1Var.f50607Y = zG;
                    com.airbnb.epoxy.b0<t1, AbstractC3235l.a> b0Var = new com.airbnb.epoxy.b0() { // from class: X8.y
                        @Override // com.airbnb.epoxy.b0
                        public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, final int i11) {
                            AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
                            ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
                            Ge ge2 = viewDataBinding instanceof Ge ? (Ge) viewDataBinding : null;
                            if (ge2 != null) {
                                final C3492t0 c3492t0 = c3492t0L;
                                final MediaEntity mediaEntity3 = mediaEntity2;
                                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X8.B
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        kotlin.jvm.internal.l.d(view);
                                        c3492t0.j(mediaEntity3, view, i11, null);
                                    }
                                };
                                ConstraintLayout constraintLayout = ge2.f70043b0;
                                constraintLayout.setOnClickListener(onClickListener);
                                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.C
                                    @Override // android.view.View.OnLongClickListener
                                    public final boolean onLongClick(View view) {
                                        kotlin.jvm.internal.l.d(view);
                                        return c3492t0.q(mediaEntity3, view, i11, null);
                                    }
                                });
                                com.apple.android.music.metrics.c.c(mediaEntity3, ge2.f30564d, i11, "ShelfItem", mediaEntity3.getId(), null, 96);
                                this.getClass();
                                ge2.f30564d.setTag(R.id.metrics_position_index, Integer.valueOf(i11));
                            }
                        }
                    };
                    t1Var.t();
                    t1Var.f50609k = b0Var;
                    Q0 q2 = new Q0(mediaEntity2, this);
                    t1Var.t();
                    t1Var.l = q2;
                    multiRoomEpoxyController.add(t1Var);
                } else {
                    mediaEntity2.getTitle();
                }
                i10++;
                z10 = z10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0220  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [com.airbnb.epoxy.w, com.apple.android.music.G1] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r30v0, types: [com.airbnb.epoxy.X, com.airbnb.epoxy.r, com.apple.android.music.room.MultiRoomEpoxyController] */
    public final void f(MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, String str, final String str2) {
        MediaEntity[] entities;
        int i10;
        String strValueOf;
        final MediaEntity[] mediaEntityArr;
        final String str3;
        ?? g10;
        EditorialNotes editorialNotes;
        MediaEntity[] entities2;
        MediaEntity mediaEntity2;
        final m0 m0Var = this;
        if (mediaEntity instanceof EditorialElement) {
            p089e.i iVar = m0Var.f26051a;
            EditorialElement editorialElement = (EditorialElement) mediaEntity;
            m0Var.d(editorialElement, l(iVar, mediaEntity), m0Var.f26053c, multiRoomEpoxyController);
            Map<String, Relationship> relationships = editorialElement.getRelationships();
            Relationship relationship = relationships != null ? relationships.get("contents") : null;
            float integer = iVar.getResources().getInteger(R.integer.grid_a_column_count);
            Integer numValueOf = (relationship == null || (entities2 = relationship.getEntities()) == null || (mediaEntity2 = (MediaEntity) p042bi.n.S(entities2)) == null) ? null : Integer.valueOf(mediaEntity2.getContentType());
            int i11 = (numValueOf != null && numValueOf.intValue() == 9) ? 3 : 4;
            editorialElement.getKind();
            editorialElement.getEditorialTitle();
            if (relationship != null) {
                relationship.getEntities();
            }
            Objects.toString(relationship);
            String editorialTitle = editorialElement.getEditorialTitle();
            final C3492t0 c3492t0L = l(iVar, editorialElement);
            Map<String, Relationship> relationships2 = editorialElement.getRelationships();
            Relationship relationship2 = relationships2 != null ? relationships2.get("contents") : null;
            if (relationship2 == null || (entities = relationship2.getEntities()) == null || entities.length == 0) {
                return;
            }
            p054c8.a aVar = new p054c8.a();
            aVar.p("element:" + editorialElement.getId() + ":carousel");
            MediaEntity mediaEntity3 = (MediaEntity) p042bi.n.S(entities);
            Integer numValueOf2 = mediaEntity3 != null ? Integer.valueOf(mediaEntity3.getContentType()) : null;
            int dimensionPixelSize = iVar.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
            int dimensionPixelSize2 = m0Var.f26058h;
            if (numValueOf2 != null && numValueOf2.intValue() == 1) {
                dimensionPixelSize2 -= iVar.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16);
            }
            aVar.L(iVar.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16) + m0Var.f26060j);
            aVar.K(new Carousel.b(dimensionPixelSize2, dimensionPixelSize, m0Var.f26058h, iVar.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), 0));
            aVar.D(i11);
            aVar.G(integer);
            ArrayList arrayList = new ArrayList();
            int length = entities.length;
            int i12 = 0;
            int i13 = 0;
            while (i12 < length) {
                int i14 = i12;
                final MediaEntity mediaEntity4 = entities[i14];
                int i15 = i13 + 1;
                EditorialElement editorialElement2 = editorialElement;
                if (mediaEntity4.getContentType() == 9) {
                    String id2 = editorialElement2.getId();
                    mediaEntity4.getTitle();
                    mediaEntity4.getPersistentId();
                    Objects.toString(mediaEntity4.getLibraryAttributes());
                    g10 = new G1();
                    String str4 = editorialTitle;
                    g10.p("element:" + id2 + ":relationship:" + mediaEntity4.getId());
                    String title = mediaEntity4.getTitle();
                    g10.t();
                    g10.f38006x = title;
                    boolean zIsExplicit = mediaEntity4.isExplicit();
                    g10.t();
                    g10.f38001H = zIsExplicit;
                    Attributes attributes = mediaEntity4.getAttributes();
                    String str5 = (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null) ? null : editorialNotes.getShort();
                    g10.t();
                    g10.f38007y = str5;
                    String imageUrl = mediaEntity4.getImageUrl();
                    g10.t();
                    g10.f38003M = imageUrl;
                    String artworkBGColor = mediaEntity4.getArtworkBGColor();
                    g10.t();
                    g10.f38004Q = artworkBGColor;
                    g10.t();
                    g10.f38002L = i13 % i11;
                    m0Var = this;
                    MediaEntity[] mediaEntityArr2 = entities;
                    str3 = str4;
                    G g11 = new G(m0Var, mediaEntity4, str3, mediaEntityArr2, c3492t0L);
                    g10.t();
                    g10.f38005k = g11;
                    I3.B b10 = new I3.B(m0Var, mediaEntity4);
                    g10.t();
                    g10.l = b10;
                    mediaEntityArr = mediaEntityArr2;
                    i10 = i11;
                } else {
                    MediaEntity[] mediaEntityArr3 = entities;
                    String str6 = editorialTitle;
                    String id3 = editorialElement2.getId();
                    mediaEntity4.getTitle();
                    mediaEntity4.getPersistentId();
                    Objects.toString(mediaEntity4.getLibraryAttributes());
                    com.apple.android.music.download.controller.a.f43025a.getClass();
                    int i16 = com.apple.android.music.download.controller.a.i(mediaEntity4);
                    i10 = i11;
                    s1 s1Var = new s1();
                    s1Var.p("element:" + id3 + ":relationship:" + mediaEntity4.getId());
                    if (kotlin.jvm.internal.l.c(str, "Grid") || kotlin.jvm.internal.l.c(str, "Grid+ShortCopy")) {
                        Calendar calendar = Calendar.getInstance();
                        kotlin.jvm.internal.l.f(calendar, "getInstance(...)");
                        Attributes attributes2 = mediaEntity4.getAttributes();
                        Date releaseDate = attributes2 != null ? attributes2.getReleaseDate() : null;
                        Attributes attributes3 = mediaEntity4.getAttributes();
                        if ((attributes3 != null ? attributes3.getAlbumName() : null) != null && releaseDate != null) {
                            calendar.setTime(releaseDate);
                            Attributes attributes4 = mediaEntity4.getAttributes();
                            String albumName = attributes4 != null ? attributes4.getAlbumName() : null;
                            strValueOf = albumName + " • " + calendar.get(1);
                        } else if (releaseDate == null) {
                            Attributes attributes5 = mediaEntity4.getAttributes();
                            if (attributes5 != null) {
                                strValueOf = attributes5.getAlbumName();
                            } else {
                                strValueOf = null;
                            }
                        } else {
                            strValueOf = String.valueOf(calendar.get(1));
                        }
                    } else {
                        strValueOf = null;
                    }
                    s1Var.t();
                    s1Var.f48703H = strValueOf;
                    String title2 = mediaEntity4.getTitle();
                    s1Var.t();
                    s1Var.f48704L = title2;
                    String strK = m0Var.k(mediaEntity4, str);
                    s1Var.t();
                    s1Var.f48706Q = strK;
                    boolean zIsExplicit2 = mediaEntity4.isExplicit();
                    s1Var.t();
                    s1Var.f48715b0 = zIsExplicit2;
                    boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity4);
                    s1Var.t();
                    s1Var.f48714a0 = zG;
                    String imageUrl2 = mediaEntity4.getImageUrl();
                    s1Var.t();
                    s1Var.f48718x = imageUrl2;
                    String artworkBGColor2 = mediaEntity4.getArtworkBGColor();
                    s1Var.t();
                    s1Var.f48719y = artworkBGColor2;
                    s1Var.t();
                    s1Var.f48712Y = true;
                    int contentType = mediaEntity4.getContentType();
                    s1Var.t();
                    s1Var.f48707T = contentType;
                    Long persistentId = mediaEntity4.getPersistentId();
                    long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
                    s1Var.t();
                    s1Var.f48711X = jLongValue;
                    s1Var.t();
                    s1Var.f48709V = i16;
                    s1Var.t();
                    s1Var.f48713Z = false;
                    Boolean bool = Boolean.FALSE;
                    s1Var.t();
                    s1Var.f48710W = bool;
                    float imageAspectRatio = mediaEntity4.getImageAspectRatio();
                    s1Var.t();
                    s1Var.f48708U = imageAspectRatio;
                    Integer numValueOf3 = Integer.valueOf(i13 % i10);
                    s1Var.t();
                    s1Var.f48705M = numValueOf3;
                    m0Var = this;
                    mediaEntityArr = mediaEntityArr3;
                    str3 = str6;
                    com.airbnb.epoxy.b0<s1, AbstractC3235l.a> b0Var = new com.airbnb.epoxy.b0() { // from class: X8.H
                        @Override // com.airbnb.epoxy.b0
                        public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, final int i17) {
                            ViewDataBinding viewDataBinding = ((AbstractC3235l.a) obj).f37500a;
                            AbstractC6219ye abstractC6219ye = viewDataBinding instanceof AbstractC6219ye ? (AbstractC6219ye) viewDataBinding : null;
                            if (abstractC6219ye != null) {
                                String strValueOf2 = String.valueOf(327);
                                View view = abstractC6219ye.f30564d;
                                kotlin.jvm.internal.l.f(view, "getRoot(...)");
                                final MediaEntity mediaEntity5 = mediaEntity4;
                                MediaEntity[] mediaEntityArr4 = mediaEntityArr;
                                final C3492t0 c3492t0 = c3492t0L;
                                m0 m0Var2 = this.f25908a;
                                m0Var2.getClass();
                                view.setOnClickListener(new J(strValueOf2, mediaEntityArr4, mediaEntity5, c3492t0, i17, str3, m0Var2, str2));
                                view.setOnLongClickListener(new K(i17, c3492t0, mediaEntity5));
                                abstractC6219ye.f73978g0.setMediaEntity(mediaEntity5);
                                abstractC6219ye.f73974c0.setOnClickListener(new View.OnClickListener() { // from class: X8.I
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        MediaEntity mediaEntity6 = mediaEntity5;
                                        mediaEntity6.getTitle();
                                        mediaEntity6.getId();
                                        mediaEntity6.getPersistentId();
                                        kotlin.jvm.internal.l.d(view2);
                                        c3492t0.q(mediaEntity6, view2, i17, null);
                                    }
                                });
                            }
                        }
                    };
                    s1Var.t();
                    s1Var.f48717k = b0Var;
                    A6.c cVar = new A6.c(m0Var, mediaEntity4);
                    s1Var.t();
                    s1Var.l = cVar;
                    g10 = s1Var;
                }
                arrayList.add(g10);
                i12 = i14 + 1;
                editorialTitle = str3;
                entities = mediaEntityArr;
                i13 = i15;
                editorialElement = editorialElement2;
                i11 = i10;
            }
            aVar.F(arrayList);
            multiRoomEpoxyController.add(aVar);
        }
    }

    public final void g(MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, int i10, String str) {
        EditorialElement editorialElement;
        x1 x1Var;
        MediaEntity mediaEntity2;
        Relationship relationship;
        String str2 = str;
        if (mediaEntity instanceof EditorialElement) {
            EditorialElement editorialElement2 = (EditorialElement) mediaEntity;
            Map<String, Relationship> relationships = editorialElement2.getRelationships();
            MediaEntity[] entities = (relationships == null || (relationship = relationships.get("contents")) == null) ? null : relationship.getEntities();
            Integer numValueOf = (entities == null || (mediaEntity2 = (MediaEntity) p042bi.n.S(entities)) == null) ? null : Integer.valueOf(mediaEntity2.getContentType());
            p089e.i iVar = this.f26051a;
            int integer = (numValueOf != null && numValueOf.intValue() == 6 && str2.equals("SmallStack")) ? 1 : iVar.getResources().getInteger(R.integer.expanded_swoosh_columns_two);
            C3492t0 c3492t0L = l(iVar, mediaEntity);
            d(editorialElement2, c3492t0L, integer, multiRoomEpoxyController);
            if (entities != null) {
                p054c8.a aVar = new p054c8.a();
                aVar.p("element:" + editorialElement2.getId() + ":carousel");
                aVar.G((float) integer);
                aVar.L(this.f26060j);
                int dimensionPixelSize = iVar.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
                int dimensionPixelSize2 = iVar.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom);
                int i11 = this.f26059i;
                int i12 = this.f26058h;
                aVar.K(new Carousel.b(i12, dimensionPixelSize, i12, dimensionPixelSize2, i11));
                aVar.E(editorialElement2.getId());
                editorialElement2.getId();
                editorialElement2.getTitle();
                aVar.H(new V(this, mediaEntity, i10));
                aVar.J(new W(this, mediaEntity, i10));
                ArrayList arrayList = new ArrayList();
                int length = entities.length;
                int i13 = 0;
                while (i13 < length) {
                    MediaEntity mediaEntity3 = entities[i13];
                    if (mediaEntity3.getAttributes() != null) {
                        float fE = com.apple.android.music.collection.mediaapi.controller.b.c.e(mediaEntity3, iVar, numValueOf, str2);
                        String strC = com.apple.android.music.collection.mediaapi.controller.b.c.c(mediaEntity3, str2);
                        String strF = com.apple.android.music.collection.mediaapi.controller.b.c.f(mediaEntity3, iVar, numValueOf, str2);
                        x1Var = new x1();
                        editorialElement = editorialElement2;
                        x1Var.p("element:" + editorialElement.getId() + ":relationship:" + mediaEntity3.getId());
                        String artworkBGColor = mediaEntity3.getArtworkBGColor();
                        x1Var.t();
                        x1Var.f51698y = artworkBGColor;
                        Integer numValueOf2 = Integer.valueOf(mediaEntity3.getContentType());
                        x1Var.t();
                        x1Var.f51692T = numValueOf2;
                        EnumC3607i0 enumC3607i0A = EnumC3607i0.a(mediaEntity3);
                        x1Var.t();
                        x1Var.f51688H = enumC3607i0A;
                        String imageUrl = mediaEntity3.getImageUrl();
                        x1Var.t();
                        x1Var.f51697x = imageUrl;
                        x1Var.t();
                        x1Var.f51693U = fE;
                        String title = mediaEntity3.getTitle();
                        x1Var.t();
                        x1Var.f51689L = title;
                        x1Var.t();
                        x1Var.f51690M = strF;
                        x1Var.t();
                        x1Var.f51691Q = strC;
                        EnumC3607i0 enumC3607i0A2 = EnumC3607i0.a(mediaEntity3);
                        x1Var.t();
                        x1Var.f51688H = enumC3607i0A2;
                        boolean zIsExplicit = mediaEntity3.isExplicit();
                        x1Var.t();
                        x1Var.f51694V = zIsExplicit;
                        boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity3);
                        x1Var.t();
                        x1Var.f51695W = zG;
                        Z z10 = new Z(mediaEntity3, this, c3492t0L);
                        x1Var.t();
                        x1Var.f51696k = z10;
                        a0 a0Var = new a0(this, mediaEntity3);
                        x1Var.t();
                        x1Var.l = a0Var;
                    } else {
                        editorialElement = editorialElement2;
                        mediaEntity3.getTitle();
                        x1Var = null;
                    }
                    if (x1Var != null) {
                        arrayList.add(x1Var);
                    }
                    i13++;
                    str2 = str;
                    length = length;
                    editorialElement2 = editorialElement;
                    entities = entities;
                    numValueOf = numValueOf;
                }
                aVar.F(arrayList);
                multiRoomEpoxyController.add(aVar);
            }
        }
    }

    public final void i(MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, String str) {
        F1 f10;
        MediaEntity mediaEntity2;
        Relationship relationship;
        MediaEntity mediaEntity3 = mediaEntity;
        Map<String, Relationship> relationships = mediaEntity3.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship = relationships.get("contents")) == null) ? null : relationship.getEntities();
        Integer numValueOf = (entities == null || (mediaEntity2 = (MediaEntity) p042bi.n.S(entities)) == null) ? null : Integer.valueOf(mediaEntity2.getContentType());
        p089e.i iVar = this.f26051a;
        int integer = (numValueOf != null && numValueOf.intValue() == 4) ? iVar.getResources().getInteger(R.integer.grid_a_column_count) : this.f26053c;
        C3492t0 c3492t0L = l(iVar, mediaEntity3);
        d((EditorialElement) mediaEntity3, c3492t0L, integer, multiRoomEpoxyController);
        if (entities != null) {
            l0 l0Var = new l0(this);
            l0Var.p("element:" + mediaEntity3.getId() + ":carousel");
            l0Var.G((float) integer);
            l0Var.L(this.f26060j);
            int dimensionPixelSize = iVar.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
            int dimensionPixelSize2 = iVar.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom);
            int i10 = this.f26059i;
            int i11 = this.f26058h;
            l0Var.K(new Carousel.b(i11, dimensionPixelSize, i11, dimensionPixelSize2, i10));
            l0Var.E(mediaEntity3.getId());
            l0Var.H(new E1.M(6));
            l0Var.J(new C0984b(8));
            mediaEntity3.getId();
            mediaEntity3.getTitle();
            ArrayList arrayList = new ArrayList();
            int length = entities.length;
            int i12 = 0;
            while (i12 < length) {
                MediaEntity mediaEntity4 = entities[i12];
                if (mediaEntity4.getAttributes() != null) {
                    String strC = com.apple.android.music.collection.mediaapi.controller.b.c.c(mediaEntity4, str);
                    String strK = k(mediaEntity4, str);
                    f10 = new F1();
                    f10.p("element:" + mediaEntity3.getId() + ":relationship:" + mediaEntity4.getId());
                    String imageUrl = mediaEntity4.getImageUrl();
                    f10.t();
                    f10.f37988Q = imageUrl;
                    float imageAspectRatio = mediaEntity4.getImageAspectRatio();
                    f10.t();
                    f10.f37990x = imageAspectRatio;
                    String title = mediaEntity4.getTitle();
                    f10.t();
                    f10.f37991y = title;
                    int contentType = mediaEntity4.getContentType();
                    f10.t();
                    f10.f37987M = contentType;
                    f10.t();
                    f10.f37985H = strK;
                    f10.t();
                    f10.f37986L = strC;
                    j0 j0Var = new j0(mediaEntity4, this, c3492t0L);
                    f10.t();
                    f10.f37989k = j0Var;
                    k0 k0Var = new k0(this, mediaEntity4);
                    f10.t();
                    f10.l = k0Var;
                } else {
                    mediaEntity4.getTitle();
                    f10 = null;
                }
                if (f10 != null) {
                    arrayList.add(f10);
                }
                i12++;
                mediaEntity3 = mediaEntity;
            }
            l0Var.F(arrayList);
            multiRoomEpoxyController.add(l0Var);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String j(MediaEntity mediaEntity, String str) {
        EditorialNotes editorialNotes;
        EditorialNotes editorialNotes2;
        EditorialNotes editorialNotes3;
        if (this.f26051a.getResources().getBoolean(R.bool.is_tablet)) {
            if (mediaEntity.getContentType() == 9 || str == null) {
                return null;
            }
            switch (str.hashCode()) {
                case -1921703161:
                    if (!str.equals("Default+ShortCopy")) {
                        return null;
                    }
                    break;
                case -1691647196:
                    if (!str.equals("Exclusive+ShortCopy")) {
                        return null;
                    }
                    break;
                case -535407425:
                    if (!str.equals("Default+Copy")) {
                        return null;
                    }
                    break;
                case -4463014:
                    if (!str.equals("Spotlight+ShortCopy")) {
                        return null;
                    }
                    break;
                case 854434316:
                    if (!str.equals("Grid+ShortCopy")) {
                        return null;
                    }
                    break;
                default:
                    return null;
            }
            if (mediaEntity.getContentType() != 6) {
                return mediaEntity.getShortName();
            }
            Attributes attributes = mediaEntity.getAttributes();
            if (attributes == null || (editorialNotes3 = attributes.getEditorialNotes()) == null) {
                return null;
            }
            return editorialNotes3.getShort();
        }
        if (kotlin.jvm.internal.l.c(str, "Grid+ShortCopy") && (mediaEntity.getContentType() == 3 || mediaEntity.getContentType() == 5)) {
            return null;
        }
        if (kotlin.jvm.internal.l.c(str, "Exclusive+Copy") && mediaEntity.getContentType() == 2) {
            Attributes attributes2 = mediaEntity.getAttributes();
            if (attributes2 == null || (editorialNotes2 = attributes2.getEditorialNotes()) == null) {
                return null;
            }
            return editorialNotes2.getShort();
        }
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1921703161:
                if (!str.equals("Default+ShortCopy")) {
                    return null;
                }
                break;
            case -1691647196:
                if (!str.equals("Exclusive+ShortCopy")) {
                    return null;
                }
                break;
            case -535407425:
                if (!str.equals("Default+Copy")) {
                    return null;
                }
                break;
            case -4463014:
                if (!str.equals("Spotlight+ShortCopy")) {
                    return null;
                }
                break;
            case 854434316:
                if (!str.equals("Grid+ShortCopy")) {
                    return null;
                }
                break;
            default:
                return null;
        }
        Attributes attributes3 = mediaEntity.getAttributes();
        if (attributes3 == null || (editorialNotes = attributes3.getEditorialNotes()) == null) {
            return null;
        }
        return editorialNotes.getShort();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:93:0x010c  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        if (r18.equals("Grid") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r18.equals("Exclusive") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        if (r18.equals("SmallStack") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        if (r18.equals("Default") != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00e6, code lost:
    
        if (r0 != 27) goto L105;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String k(com.apple.android.music.mediaapi.models.MediaEntity r17, java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X8.m0.k(com.apple.android.music.mediaapi.models.MediaEntity, java.lang.String):java.lang.String");
    }
}
