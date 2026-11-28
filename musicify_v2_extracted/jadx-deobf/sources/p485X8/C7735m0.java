package p485X8;

import ai.C8543t;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import bi.C10075n;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.Carousel;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.C10561F1;
import com.apple.android.music.C10564G1;
import com.apple.android.music.C10575K0;
import com.apple.android.music.C14615s1;
import com.apple.android.music.C15343t1;
import com.apple.android.music.C15359u1;
import com.apple.android.music.C15603v1;
import com.apple.android.music.C15656x1;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.room.C14578h;
import com.apple.android.music.room.MultiRoomEpoxyController;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p006A6.C0077c;
import p047C3.C0514b;
import p089E1.C0953M;
import p134G4.C1505A;
import p174I3.C2181B;
import p196J4.C2620Q0;
import p196J4.C2635T1;
import p579c8.C10150a;
import p609e.ActivityC18198i;
import p733ka.C19876d;
import p829q8.AbstractC21986Ge;
import p829q8.AbstractC22088Me;
import p829q8.AbstractC22744ye;
import p829q8.C22245W2;

/* JADX INFO: renamed from: X8.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7735m0 {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f26399k = 0;

    /* JADX INFO: renamed from: a */
    public final ActivityC18198i f26400a;

    /* JADX INFO: renamed from: b */
    public final int f26401b;

    /* JADX INFO: renamed from: c */
    public final int f26402c;

    /* JADX INFO: renamed from: d */
    public final int f26403d;

    /* JADX INFO: renamed from: e */
    public final int f26404e;

    /* JADX INFO: renamed from: f */
    public final C22245W2 f26405f;

    /* JADX INFO: renamed from: g */
    public final C14578h f26406g;

    /* JADX INFO: renamed from: h */
    public final int f26407h;

    /* JADX INFO: renamed from: i */
    public final int f26408i;

    /* JADX INFO: renamed from: j */
    public final int f26409j;

    public C7735m0(ActivityC18198i mCtx) {
        C19981l.m26525g(mCtx, "mCtx");
        this.f26400a = mCtx;
        this.f26401b = mCtx.getResources().getInteger(R.integer.grid_a_column_count);
        this.f26402c = mCtx.getResources().getInteger(R.integer.grid_b_column_count);
        this.f26403d = mCtx.getResources().getInteger(R.integer.grid_c_column_count);
        this.f26404e = 2;
        this.f26405f = new C22245W2();
        this.f26406g = new C14578h();
        this.f26407h = mCtx.getResources().getDimensionPixelSize(R.dimen.endMargin);
        this.f26408i = mCtx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_item_spacing_gutter);
        this.f26409j = mCtx.getResources().getDimensionPixelSize(R.dimen.dynamic_grid_peek);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m10217c(C7735m0 c7735m0, MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, int i10, String str, int i11) {
        if ((i11 & 8) != 0) {
            str = null;
        }
        c7735m0.m10221b(mediaEntity, multiRoomEpoxyController, i10, str, null);
    }

    /* JADX INFO: renamed from: h */
    public static void m10218h(C7735m0 c7735m0, MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, int i10) {
        Description description;
        Description description2;
        boolean z10 = (i10 & 8) == 0;
        c7735m0.getClass();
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
        C10575K0 c10575k0 = new C10575K0();
        c10575k0.m14988p(mediaEntity.getId());
        c10575k0.m14991t();
        c10575k0.f38663l = standard2;
        c10575k0.m14991t();
        c10575k0.f38664x = standard;
        c10575k0.m14991t();
        C1505A c1505a = new C1505A(c7735m0, mediaEntity);
        c10575k0.m14991t();
        c10575k0.f38662k = c1505a;
        multiRoomEpoxyController.add(c10575k0);
    }

    /* JADX INFO: renamed from: l */
    public static C11950t0 m10219l(Context ctx, MediaEntity mediaEntity) {
        C19981l.m26525g(ctx, "ctx");
        C11950t0 c11950t0 = new C11950t0(ctx, null);
        c11950t0.f42965W = mediaEntity;
        return c11950t0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x009e, code lost:
    
        r12 = r8.getResources().getInteger(com.apple.android.music.R.integer.grid_a_column_count);
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m10220a(MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, int i10, String str, String str2) {
        C15359u1 c15359u1;
        MediaEntity mediaEntity2;
        Relationship relationship;
        String str3 = str;
        if (mediaEntity instanceof EditorialElement) {
            Map<String, Relationship> relationships = mediaEntity.getRelationships();
            MediaEntity[] entities = (relationships == null || (relationship = relationships.get("contents")) == null) ? null : relationship.getEntities();
            Integer numValueOf = (entities == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities)) == null) ? null : Integer.valueOf(mediaEntity2.getContentType());
            ActivityC18198i activityC18198i = this.f26400a;
            int integer = this.f26402c;
            if (numValueOf != null && numValueOf.intValue() == 14) {
                if (C19981l.m26521c(str3, "Grid") || C19981l.m26521c(str3, "Grid+ShortCopy")) {
                    integer = activityC18198i.getResources().getInteger(R.integer.grid_a_column_count);
                }
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                if (str3 != null) {
                    if ((r6 = str3.hashCode()) != -1082579487) {
                    }
                }
            } else if (numValueOf != null && numValueOf.intValue() == 9) {
                if (str3 != null && !str3.equals("SmallStack")) {
                    str3.equals("Default+Copy");
                }
            } else if (str3 != null) {
                if ((r6 = str3.hashCode()) != -1082579487) {
                    integer = activityC18198i.getResources().getInteger(R.integer.expanded_swoosh_columns_two);
                }
            }
            C11950t0 c11950t0M10219l = m10219l(activityC18198i, mediaEntity);
            m10222d((EditorialElement) mediaEntity, c11950t0M10219l, integer, multiRoomEpoxyController);
            if (entities != null) {
                C10150a c10150a = new C10150a();
                c10150a.m14988p("element:" + mediaEntity.getId() + ":carousel");
                c10150a.m14685G((float) integer);
                c10150a.m14690L(this.f26409j);
                int dimensionPixelSize = activityC18198i.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
                int dimensionPixelSize2 = activityC18198i.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom);
                int i11 = this.f26408i;
                int i12 = this.f26407h;
                c10150a.m14689K(new Carousel.C10380b(i12, dimensionPixelSize, i12, dimensionPixelSize2, i11));
                c10150a.m14683E(mediaEntity.getId());
                mediaEntity.getId();
                mediaEntity.getTitle();
                c10150a.m14686H(new C7699O(this, mediaEntity, i10));
                c10150a.m14688J(new C7700P(this, mediaEntity, i10));
                ArrayList arrayList = new ArrayList();
                int length = entities.length;
                int i13 = 0;
                while (i13 < length) {
                    MediaEntity mediaEntity3 = entities[i13];
                    if (mediaEntity3.getAttributes() != null) {
                        float fM15434e = C10746b.c.m15434e(mediaEntity3, activityC18198i, numValueOf, str3);
                        String strM15432c = C10746b.c.m15432c(mediaEntity3, str3);
                        String strM15435f = C10746b.c.m15435f(mediaEntity3, activityC18198i, numValueOf, str3);
                        c15359u1 = new C15359u1();
                        c15359u1.m14988p("element:" + mediaEntity.getId() + ":relationship:" + mediaEntity3.getId());
                        String artworkBGColor = mediaEntity3.getArtworkBGColor();
                        c15359u1.m14991t();
                        c15359u1.f52009U = artworkBGColor;
                        int contentType = mediaEntity3.getContentType();
                        c15359u1.m14991t();
                        c15359u1.f52010V = contentType;
                        EnumC12444i0 enumC12444i0M16367a = EnumC12444i0.m16367a(mediaEntity3);
                        c15359u1.m14991t();
                        c15359u1.f52011W = enumC12444i0M16367a;
                        String imageUrl = mediaEntity3.getImageUrl();
                        c15359u1.m14991t();
                        c15359u1.f52007Q = imageUrl;
                        c15359u1.m14991t();
                        c15359u1.f52008T = fM15434e;
                        String title = mediaEntity3.getTitle();
                        c15359u1.m14991t();
                        c15359u1.f52014x = title;
                        c15359u1.m14991t();
                        c15359u1.f52015y = strM15435f;
                        c15359u1.m14991t();
                        c15359u1.f52004H = strM15432c;
                        EnumC12444i0 enumC12444i0M16367a2 = EnumC12444i0.m16367a(mediaEntity3);
                        c15359u1.m14991t();
                        c15359u1.f52011W = enumC12444i0M16367a2;
                        boolean zIsExplicit = mediaEntity3.isExplicit();
                        c15359u1.m14991t();
                        c15359u1.f52005L = zIsExplicit;
                        boolean zM15436g = C10746b.c.m15436g(mediaEntity3);
                        c15359u1.m14991t();
                        c15359u1.f52006M = zM15436g;
                        C7703T c7703t = new C7703T(mediaEntity3, this, c11950t0M10219l, str2);
                        c15359u1.m14991t();
                        c15359u1.f52012k = c7703t;
                        C7704U c7704u = new C7704U(this, mediaEntity3);
                        c15359u1.m14991t();
                        c15359u1.f52013l = c7704u;
                    } else {
                        mediaEntity3.getTitle();
                        c15359u1 = null;
                    }
                    if (c15359u1 != null) {
                        arrayList.add(c15359u1);
                    }
                    i13++;
                    str3 = str;
                    entities = entities;
                    numValueOf = numValueOf;
                    activityC18198i = activityC18198i;
                }
                c10150a.m14684F(arrayList);
                multiRoomEpoxyController.add(c10150a);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
    /* JADX INFO: renamed from: b */
    public final void m10221b(MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, final int i10, String str, final String str2) {
        C15603v1 c15603v1;
        EditorialNotes editorialNotes;
        MediaEntity mediaEntity2;
        Relationship relationship;
        final EditorialElement editorialElement = (EditorialElement) mediaEntity;
        Map<String, Relationship> relationships = editorialElement.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship = relationships.get("contents")) == null) ? null : relationship.getEntities();
        Integer numValueOf = (entities == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities)) == null) ? null : Integer.valueOf(mediaEntity2.getContentType());
        ActivityC18198i activityC18198i = this.f26400a;
        boolean z10 = activityC18198i.getResources().getBoolean(R.bool.is_tablet);
        int integer = this.f26403d;
        if (numValueOf != null && numValueOf.intValue() == 6) {
            if (z10 && str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1082579487) {
                    if (iHashCode == -4463014 ? str.equals("Spotlight+ShortCopy") : iHashCode == 1084009780 && str.equals("Spotlight")) {
                        integer = activityC18198i.getResources().getInteger(R.integer.expanded_swoosh_columns_two);
                    }
                } else if (str.equals("SmallStack")) {
                    integer = 1;
                }
            }
        } else if ((numValueOf == null || numValueOf.intValue() != 11) && ((numValueOf == null || numValueOf.intValue() != 12) && (numValueOf == null || numValueOf.intValue() != 33))) {
            int i11 = this.f26402c;
            if (numValueOf != null && numValueOf.intValue() == 14) {
                if (z10) {
                    integer = i11;
                } else if (C19981l.m26521c(str, "Exclusive") || C19981l.m26521c(str, "Exclusive+Copy")) {
                    integer = 1;
                } else {
                    integer = this.f26404e;
                }
            } else if (numValueOf != null && numValueOf.intValue() == 2 ? C19981l.m26521c(str, "Exclusive") || C19981l.m26521c(str, "Exclusive+Copy") : numValueOf != null && numValueOf.intValue() == 9 && (C19981l.m26521c(str, "Exclusive+Copy") || C19981l.m26521c(str, "Exclusive"))) {
                integer = 1;
            } else {
                integer = i11;
            }
        }
        final C11950t0 c11950t0M10219l = m10219l(activityC18198i, editorialElement);
        m10222d(editorialElement, c11950t0M10219l, integer, multiRoomEpoxyController);
        if (entities != null) {
            C10150a c10150a = new C10150a();
            c10150a.m14988p("element:" + editorialElement.getId() + ":carousel");
            c10150a.m14685G((float) integer);
            c10150a.m14690L(this.f26409j);
            int dimensionPixelSize = activityC18198i.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
            int dimensionPixelSize2 = activityC18198i.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom);
            int i12 = this.f26408i;
            int i13 = this.f26407h;
            c10150a.m14689K(new Carousel.C10380b(i13, dimensionPixelSize, i13, dimensionPixelSize2, i12));
            c10150a.m14683E(editorialElement.getId());
            editorialElement.getId();
            editorialElement.getTitle();
            c10150a.m14686H(new InterfaceC10411b0() { // from class: X8.x
                @Override // com.airbnb.epoxy.InterfaceC10411b0
                public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i14) {
                    C14578h c14578h = this.f26437a.f26406g;
                    EditorialElement editorialElement2 = editorialElement;
                    c14578h.getClass();
                    C14578h.m18852a(editorialElement2, i10);
                }
            });
            c10150a.m14688J(new C2635T1(this, editorialElement, i10));
            ArrayList arrayList = new ArrayList();
            int length = entities.length;
            int i14 = 0;
            while (i14 < length) {
                final MediaEntity mediaEntity3 = entities[i14];
                if (mediaEntity3.getAttributes() != null) {
                    String strM10227j = m10227j(mediaEntity3, str);
                    mediaEntity3.getContentType();
                    Attributes attributes = mediaEntity3.getAttributes();
                    if (attributes != null && (editorialNotes = attributes.getEditorialNotes()) != null) {
                        editorialNotes.getShort();
                    }
                    c15603v1 = new C15603v1();
                    c15603v1.m14988p("element:" + editorialElement.getId() + ":relationship:" + mediaEntity3.getId());
                    String artworkBGColor = mediaEntity3.getArtworkBGColor();
                    c15603v1.m14991t();
                    c15603v1.f52893H = artworkBGColor;
                    Integer numValueOf2 = Integer.valueOf(mediaEntity3.getContentType());
                    c15603v1.m14991t();
                    c15603v1.f52899V = numValueOf2;
                    EnumC12444i0 enumC12444i0M16367a = EnumC12444i0.m16367a(mediaEntity3);
                    c15603v1.m14991t();
                    c15603v1.f52895M = enumC12444i0M16367a;
                    String imageUrl = mediaEntity3.getImageUrl();
                    c15603v1.m14991t();
                    c15603v1.f52911y = imageUrl;
                    float imageAspectRatio = mediaEntity3.getImageAspectRatio();
                    c15603v1.m14991t();
                    c15603v1.f52900W = imageAspectRatio;
                    Integer numValueOf3 = Integer.valueOf(this.f26405f.mo16509b(mediaEntity3.toCollectionItemView(null, false)));
                    c15603v1.m14991t();
                    c15603v1.f52894L = numValueOf3;
                    String title = mediaEntity3.getTitle();
                    c15603v1.m14991t();
                    c15603v1.f52896Q = title;
                    String strM10228k = m10228k(mediaEntity3, str);
                    c15603v1.m14991t();
                    c15603v1.f52897T = strM10228k;
                    c15603v1.m14991t();
                    c15603v1.f52898U = strM10227j;
                    boolean zIsExplicit = mediaEntity3.isExplicit();
                    c15603v1.m14991t();
                    c15603v1.f52902Y = zIsExplicit;
                    boolean zM15436g = C10746b.c.m15436g(mediaEntity3);
                    c15603v1.m14991t();
                    c15603v1.f52903Z = zM15436g;
                    InterfaceC10411b0<C15603v1, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: X8.L
                        @Override // com.airbnb.epoxy.InterfaceC10411b0
                        public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, final int i15) {
                            AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
                            ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
                            AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
                            if (abstractC22088Me != null) {
                                final C11950t0 c11950t0 = c11950t0M10219l;
                                final MediaEntity mediaEntity4 = mediaEntity3;
                                final String str3 = str2;
                                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X8.z
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        Bundle bundleM2b = C0001b.m2b(view);
                                        bundleM2b.putString(MediaEntity.KEY_RECOMMENDATION_ID, str3);
                                        Unit unit = Unit.f64582a;
                                        c11950t0.mo2719j(mediaEntity4, view, i15, bundleM2b);
                                    }
                                };
                                ConstraintLayout constraintLayout = abstractC22088Me.f72294c0;
                                constraintLayout.setOnClickListener(onClickListener);
                                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.A
                                    @Override // android.view.View.OnLongClickListener
                                    public final boolean onLongClick(View view) {
                                        C19981l.m26522d(view);
                                        return c11950t0.mo2721q(mediaEntity4, view, i15, null);
                                    }
                                });
                                C13332c.m16932c(mediaEntity4, abstractC22088Me.f31017d, i15, "ShelfItem", mediaEntity4.getId(), null, 96);
                                this.getClass();
                                abstractC22088Me.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i15));
                            }
                        }
                    };
                    c15603v1.m14991t();
                    c15603v1.f52908k = interfaceC10411b0;
                    InterfaceC10427i0<C15603v1, AbstractC10432l.a> interfaceC10427i0 = new InterfaceC10427i0(this) { // from class: X8.M

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ C7735m0 f26282b;

                        {
                            this.f26282b = this;
                        }

                        @Override // com.airbnb.epoxy.InterfaceC10427i0
                        /* JADX INFO: renamed from: g */
                        public final void mo218g(AbstractC10469w abstractC10469w, Object obj, int i15) {
                            AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
                            if (i15 == 0) {
                                ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
                                AbstractC22088Me abstractC22088Me = viewDataBinding instanceof AbstractC22088Me ? (AbstractC22088Me) viewDataBinding : null;
                                if (abstractC22088Me != null) {
                                    Object tag = abstractC22088Me.f31017d.getTag(R.id.metrics_position_index);
                                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                                    int iIntValue = num != null ? num.intValue() : -1;
                                    MediaEntity mediaEntity4 = mediaEntity3;
                                    C13332c.m16932c(mediaEntity4, abstractC22088Me.f31017d, iIntValue, "ShelfItem", mediaEntity4.getId(), null, 96);
                                    this.f26282b.getClass();
                                }
                            }
                        }
                    };
                    c15603v1.m14991t();
                    c15603v1.f52910x = interfaceC10427i0;
                } else {
                    mediaEntity3.getTitle();
                    c15603v1 = null;
                }
                if (c15603v1 != null) {
                    arrayList.add(c15603v1);
                }
                i14++;
                entities = entities;
                editorialElement = editorialElement;
            }
            c10150a.m14684F(arrayList);
            multiRoomEpoxyController.add(c10150a);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m10222d(EditorialElement editorialElement, C11950t0 c11950t0, int i10, AbstractC10449r abstractC10449r) {
        Title title;
        Relationship relationship;
        MediaEntity[] entities;
        Relationship relationship2;
        Map<String, Relationship> relationships = editorialElement.getRelationships();
        String stringForDisplay = null;
        MediaEntity[] entities2 = (relationships == null || (relationship2 = relationships.get("contents")) == null) ? null : relationship2.getEntities();
        Map<String, Relationship> relationships2 = editorialElement.getRelationships();
        boolean z10 = (((relationships2 == null || (relationship = relationships2.get(EditorialElement.Relationship.ROOM)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities)) == null || entities2 == null || entities2.length == 0 || entities2.length <= i10) ? false : true;
        C8543t c8543t = C19876d.f64268a;
        C22245W2 c22245w2 = this.f26405f;
        Attributes attributes = editorialElement.getAttributes();
        if (attributes != null && (title = attributes.getTitle()) != null) {
            stringForDisplay = title.getStringForDisplay();
        }
        C19876d.a.m26333a(abstractC10449r, this.f26400a, c22245w2, editorialElement, null, c11950t0, stringForDisplay, Boolean.valueOf(z10), true);
    }

    /* JADX INFO: renamed from: e */
    public final void m10223e(MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, String str) {
        Relationship relationship;
        boolean z10 = true;
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship = relationships.get("contents")) == null) ? null : relationship.getEntities();
        if ((entities != null ? entities.length : 0) < 1) {
            return;
        }
        ActivityC18198i activityC18198i = this.f26400a;
        final C11950t0 c11950t0M10219l = m10219l(activityC18198i, mediaEntity);
        m10222d((EditorialElement) mediaEntity, c11950t0M10219l, this.f26401b, multiRoomEpoxyController);
        if (entities != null) {
            int length = entities.length;
            int i10 = 0;
            while (i10 < length) {
                final MediaEntity mediaEntity2 = entities[i10];
                if (mediaEntity2.getAttributes() != null) {
                    String strM10227j = m10227j(mediaEntity2, str);
                    m10228k(mediaEntity2, str);
                    mediaEntity2.getContentType();
                    C15343t1 c15343t1 = new C15343t1();
                    c15343t1.m14988p("element:" + mediaEntity2.getId() + ":relationship:" + mediaEntity2.getId());
                    String artworkBGColor = mediaEntity2.getArtworkBGColor();
                    c15343t1.m14991t();
                    c15343t1.f51983y = artworkBGColor;
                    Integer numValueOf = Integer.valueOf(mediaEntity2.getContentType());
                    c15343t1.m14991t();
                    c15343t1.f51974U = numValueOf;
                    EnumC12444i0 enumC12444i0M16367a = EnumC12444i0.m16367a(mediaEntity2);
                    c15343t1.m14991t();
                    c15343t1.f51970L = enumC12444i0M16367a;
                    String imageUrl = mediaEntity2.getImageUrl();
                    c15343t1.m14991t();
                    c15343t1.f51982x = imageUrl;
                    float imageAspectRatio = mediaEntity2.getImageAspectRatio();
                    c15343t1.m14991t();
                    c15343t1.f51975V = imageAspectRatio;
                    Float fValueOf = Float.valueOf(activityC18198i.getResources().getDimension(R.dimen.default_padding));
                    c15343t1.m14991t();
                    c15343t1.f51979Z = fValueOf;
                    Integer numValueOf2 = Integer.valueOf(this.f26405f.mo16509b(mediaEntity2.toCollectionItemView(null, false)));
                    c15343t1.m14991t();
                    c15343t1.f51969H = numValueOf2;
                    String title = mediaEntity2.getTitle();
                    c15343t1.m14991t();
                    c15343t1.f51971M = title;
                    String strM10228k = m10228k(mediaEntity2, str);
                    c15343t1.m14991t();
                    c15343t1.f51972Q = strM10228k;
                    c15343t1.m14991t();
                    c15343t1.f51973T = strM10227j;
                    boolean zIsExplicit = mediaEntity2.isExplicit();
                    c15343t1.m14991t();
                    c15343t1.f51977X = zIsExplicit;
                    boolean zM15436g = C10746b.c.m15436g(mediaEntity2);
                    c15343t1.m14991t();
                    c15343t1.f51978Y = zM15436g;
                    InterfaceC10411b0<C15343t1, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: X8.y
                        @Override // com.airbnb.epoxy.InterfaceC10411b0
                        public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, final int i11) {
                            AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
                            ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
                            AbstractC21986Ge abstractC21986Ge = viewDataBinding instanceof AbstractC21986Ge ? (AbstractC21986Ge) viewDataBinding : null;
                            if (abstractC21986Ge != null) {
                                final C11950t0 c11950t0 = c11950t0M10219l;
                                final MediaEntity mediaEntity3 = mediaEntity2;
                                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X8.B
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        C19981l.m26522d(view);
                                        c11950t0.mo2719j(mediaEntity3, view, i11, null);
                                    }
                                };
                                ConstraintLayout constraintLayout = abstractC21986Ge.f71751b0;
                                constraintLayout.setOnClickListener(onClickListener);
                                constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: X8.C
                                    @Override // android.view.View.OnLongClickListener
                                    public final boolean onLongClick(View view) {
                                        C19981l.m26522d(view);
                                        return c11950t0.mo2721q(mediaEntity3, view, i11, null);
                                    }
                                });
                                C13332c.m16932c(mediaEntity3, abstractC21986Ge.f31017d, i11, "ShelfItem", mediaEntity3.getId(), null, 96);
                                this.getClass();
                                abstractC21986Ge.f31017d.setTag(R.id.metrics_position_index, Integer.valueOf(i11));
                            }
                        }
                    };
                    c15343t1.m14991t();
                    c15343t1.f51980k = interfaceC10411b0;
                    C2620Q0 c2620q0 = new C2620Q0(mediaEntity2, this);
                    c15343t1.m14991t();
                    c15343t1.f51981l = c2620q0;
                    multiRoomEpoxyController.add(c15343t1);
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
    /* JADX INFO: renamed from: f */
    public final void m10224f(MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, String str, final String str2) {
        MediaEntity[] entities;
        int i10;
        String strValueOf;
        final MediaEntity[] mediaEntityArr;
        final String str3;
        ?? c10564g1;
        EditorialNotes editorialNotes;
        MediaEntity[] entities2;
        MediaEntity mediaEntity2;
        final C7735m0 c7735m0 = this;
        if (mediaEntity instanceof EditorialElement) {
            ActivityC18198i activityC18198i = c7735m0.f26400a;
            EditorialElement editorialElement = (EditorialElement) mediaEntity;
            c7735m0.m10222d(editorialElement, m10219l(activityC18198i, mediaEntity), c7735m0.f26402c, multiRoomEpoxyController);
            Map<String, Relationship> relationships = editorialElement.getRelationships();
            Relationship relationship = relationships != null ? relationships.get("contents") : null;
            float integer = activityC18198i.getResources().getInteger(R.integer.grid_a_column_count);
            Integer numValueOf = (relationship == null || (entities2 = relationship.getEntities()) == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities2)) == null) ? null : Integer.valueOf(mediaEntity2.getContentType());
            int i11 = (numValueOf != null && numValueOf.intValue() == 9) ? 3 : 4;
            editorialElement.getKind();
            editorialElement.getEditorialTitle();
            if (relationship != null) {
                relationship.getEntities();
            }
            Objects.toString(relationship);
            String editorialTitle = editorialElement.getEditorialTitle();
            final C11950t0 c11950t0M10219l = m10219l(activityC18198i, editorialElement);
            Map<String, Relationship> relationships2 = editorialElement.getRelationships();
            Relationship relationship2 = relationships2 != null ? relationships2.get("contents") : null;
            if (relationship2 == null || (entities = relationship2.getEntities()) == null || entities.length == 0) {
                return;
            }
            C10150a c10150a = new C10150a();
            c10150a.m14988p("element:" + editorialElement.getId() + ":carousel");
            MediaEntity mediaEntity3 = (MediaEntity) C10075n.m14359S(entities);
            Integer numValueOf2 = mediaEntity3 != null ? Integer.valueOf(mediaEntity3.getContentType()) : null;
            int dimensionPixelSize = activityC18198i.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
            int dimensionPixelSize2 = c7735m0.f26407h;
            if (numValueOf2 != null && numValueOf2.intValue() == 1) {
                dimensionPixelSize2 -= activityC18198i.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16);
            }
            c10150a.m14690L(activityC18198i.getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16) + c7735m0.f26409j);
            c10150a.m14689K(new Carousel.C10380b(dimensionPixelSize2, dimensionPixelSize, c7735m0.f26407h, activityC18198i.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom), 0));
            c10150a.m14682D(i11);
            c10150a.m14685G(integer);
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
                    c10564g1 = new C10564G1();
                    String str4 = editorialTitle;
                    c10564g1.m14988p("element:" + id2 + ":relationship:" + mediaEntity4.getId());
                    String title = mediaEntity4.getTitle();
                    c10564g1.m14991t();
                    c10564g1.f38615x = title;
                    boolean zIsExplicit = mediaEntity4.isExplicit();
                    c10564g1.m14991t();
                    c10564g1.f38609H = zIsExplicit;
                    Attributes attributes = mediaEntity4.getAttributes();
                    String str5 = (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null) ? null : editorialNotes.getShort();
                    c10564g1.m14991t();
                    c10564g1.f38616y = str5;
                    String imageUrl = mediaEntity4.getImageUrl();
                    c10564g1.m14991t();
                    c10564g1.f38611M = imageUrl;
                    String artworkBGColor = mediaEntity4.getArtworkBGColor();
                    c10564g1.m14991t();
                    c10564g1.f38612Q = artworkBGColor;
                    c10564g1.m14991t();
                    c10564g1.f38610L = i13 % i11;
                    c7735m0 = this;
                    MediaEntity[] mediaEntityArr2 = entities;
                    str3 = str4;
                    C7691G c7691g = new C7691G(c7735m0, mediaEntity4, str3, mediaEntityArr2, c11950t0M10219l);
                    c10564g1.m14991t();
                    c10564g1.f38613k = c7691g;
                    C2181B c2181b = new C2181B(c7735m0, mediaEntity4);
                    c10564g1.m14991t();
                    c10564g1.f38614l = c2181b;
                    mediaEntityArr = mediaEntityArr2;
                    i10 = i11;
                } else {
                    MediaEntity[] mediaEntityArr3 = entities;
                    String str6 = editorialTitle;
                    String id3 = editorialElement2.getId();
                    mediaEntity4.getTitle();
                    mediaEntity4.getPersistentId();
                    Objects.toString(mediaEntity4.getLibraryAttributes());
                    C12357a.f44236a.getClass();
                    int iM16313i = C12357a.m16313i(mediaEntity4);
                    i10 = i11;
                    C14615s1 c14615s1 = new C14615s1();
                    c14615s1.m14988p("element:" + id3 + ":relationship:" + mediaEntity4.getId());
                    if (C19981l.m26521c(str, "Grid") || C19981l.m26521c(str, "Grid+ShortCopy")) {
                        Calendar calendar = Calendar.getInstance();
                        C19981l.m26524f(calendar, "getInstance(...)");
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
                    c14615s1.m14991t();
                    c14615s1.f50065H = strValueOf;
                    String title2 = mediaEntity4.getTitle();
                    c14615s1.m14991t();
                    c14615s1.f50066L = title2;
                    String strM10228k = c7735m0.m10228k(mediaEntity4, str);
                    c14615s1.m14991t();
                    c14615s1.f50068Q = strM10228k;
                    boolean zIsExplicit2 = mediaEntity4.isExplicit();
                    c14615s1.m14991t();
                    c14615s1.f50077b0 = zIsExplicit2;
                    boolean zM15436g = C10746b.c.m15436g(mediaEntity4);
                    c14615s1.m14991t();
                    c14615s1.f50076a0 = zM15436g;
                    String imageUrl2 = mediaEntity4.getImageUrl();
                    c14615s1.m14991t();
                    c14615s1.f50081x = imageUrl2;
                    String artworkBGColor2 = mediaEntity4.getArtworkBGColor();
                    c14615s1.m14991t();
                    c14615s1.f50082y = artworkBGColor2;
                    c14615s1.m14991t();
                    c14615s1.f50074Y = true;
                    int contentType = mediaEntity4.getContentType();
                    c14615s1.m14991t();
                    c14615s1.f50069T = contentType;
                    Long persistentId = mediaEntity4.getPersistentId();
                    long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
                    c14615s1.m14991t();
                    c14615s1.f50073X = jLongValue;
                    c14615s1.m14991t();
                    c14615s1.f50071V = iM16313i;
                    c14615s1.m14991t();
                    c14615s1.f50075Z = false;
                    Boolean bool = Boolean.FALSE;
                    c14615s1.m14991t();
                    c14615s1.f50072W = bool;
                    float imageAspectRatio = mediaEntity4.getImageAspectRatio();
                    c14615s1.m14991t();
                    c14615s1.f50070U = imageAspectRatio;
                    Integer numValueOf3 = Integer.valueOf(i13 % i10);
                    c14615s1.m14991t();
                    c14615s1.f50067M = numValueOf3;
                    c7735m0 = this;
                    mediaEntityArr = mediaEntityArr3;
                    str3 = str6;
                    InterfaceC10411b0<C14615s1, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: X8.H
                        @Override // com.airbnb.epoxy.InterfaceC10411b0
                        public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, final int i16) {
                            ViewDataBinding viewDataBinding = ((AbstractC10432l.a) obj).f38088a;
                            AbstractC22744ye abstractC22744ye = viewDataBinding instanceof AbstractC22744ye ? (AbstractC22744ye) viewDataBinding : null;
                            if (abstractC22744ye != null) {
                                String strValueOf2 = String.valueOf(327);
                                View view = abstractC22744ye.f31017d;
                                C19981l.m26524f(view, "getRoot(...)");
                                final MediaEntity mediaEntity5 = mediaEntity4;
                                MediaEntity[] mediaEntityArr4 = mediaEntityArr;
                                final C11950t0 c11950t0 = c11950t0M10219l;
                                C7735m0 c7735m1 = this.f26257a;
                                c7735m1.getClass();
                                view.setOnClickListener(new ViewOnClickListenerC7694J(strValueOf2, mediaEntityArr4, mediaEntity5, c11950t0, i16, str3, c7735m1, str2));
                                view.setOnLongClickListener(new ViewOnLongClickListenerC7695K(i16, c11950t0, mediaEntity5));
                                abstractC22744ye.f75686g0.setMediaEntity(mediaEntity5);
                                abstractC22744ye.f75682c0.setOnClickListener(new View.OnClickListener() { // from class: X8.I
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        MediaEntity mediaEntity6 = mediaEntity5;
                                        mediaEntity6.getTitle();
                                        mediaEntity6.getId();
                                        mediaEntity6.getPersistentId();
                                        C19981l.m26522d(view2);
                                        c11950t0.mo2721q(mediaEntity6, view2, i16, null);
                                    }
                                });
                            }
                        }
                    };
                    c14615s1.m14991t();
                    c14615s1.f50079k = interfaceC10411b0;
                    C0077c c0077c = new C0077c(c7735m0, mediaEntity4);
                    c14615s1.m14991t();
                    c14615s1.f50080l = c0077c;
                    c10564g1 = c14615s1;
                }
                arrayList.add(c10564g1);
                i12 = i14 + 1;
                editorialTitle = str3;
                entities = mediaEntityArr;
                i13 = i15;
                editorialElement = editorialElement2;
                i11 = i10;
            }
            c10150a.m14684F(arrayList);
            multiRoomEpoxyController.add(c10150a);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m10225g(MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, int i10, String str) {
        EditorialElement editorialElement;
        C15656x1 c15656x1;
        MediaEntity mediaEntity2;
        Relationship relationship;
        String str2 = str;
        if (mediaEntity instanceof EditorialElement) {
            EditorialElement editorialElement2 = (EditorialElement) mediaEntity;
            Map<String, Relationship> relationships = editorialElement2.getRelationships();
            MediaEntity[] entities = (relationships == null || (relationship = relationships.get("contents")) == null) ? null : relationship.getEntities();
            Integer numValueOf = (entities == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities)) == null) ? null : Integer.valueOf(mediaEntity2.getContentType());
            ActivityC18198i activityC18198i = this.f26400a;
            int integer = (numValueOf != null && numValueOf.intValue() == 6 && str2.equals("SmallStack")) ? 1 : activityC18198i.getResources().getInteger(R.integer.expanded_swoosh_columns_two);
            C11950t0 c11950t0M10219l = m10219l(activityC18198i, mediaEntity);
            m10222d(editorialElement2, c11950t0M10219l, integer, multiRoomEpoxyController);
            if (entities != null) {
                C10150a c10150a = new C10150a();
                c10150a.m14988p("element:" + editorialElement2.getId() + ":carousel");
                c10150a.m14685G((float) integer);
                c10150a.m14690L(this.f26409j);
                int dimensionPixelSize = activityC18198i.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
                int dimensionPixelSize2 = activityC18198i.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom);
                int i11 = this.f26408i;
                int i12 = this.f26407h;
                c10150a.m14689K(new Carousel.C10380b(i12, dimensionPixelSize, i12, dimensionPixelSize2, i11));
                c10150a.m14683E(editorialElement2.getId());
                editorialElement2.getId();
                editorialElement2.getTitle();
                c10150a.m14686H(new C7705V(this, mediaEntity, i10));
                c10150a.m14688J(new C7706W(this, mediaEntity, i10));
                ArrayList arrayList = new ArrayList();
                int length = entities.length;
                int i13 = 0;
                while (i13 < length) {
                    MediaEntity mediaEntity3 = entities[i13];
                    if (mediaEntity3.getAttributes() != null) {
                        float fM15434e = C10746b.c.m15434e(mediaEntity3, activityC18198i, numValueOf, str2);
                        String strM15432c = C10746b.c.m15432c(mediaEntity3, str2);
                        String strM15435f = C10746b.c.m15435f(mediaEntity3, activityC18198i, numValueOf, str2);
                        c15656x1 = new C15656x1();
                        editorialElement = editorialElement2;
                        c15656x1.m14988p("element:" + editorialElement.getId() + ":relationship:" + mediaEntity3.getId());
                        String artworkBGColor = mediaEntity3.getArtworkBGColor();
                        c15656x1.m14991t();
                        c15656x1.f53088y = artworkBGColor;
                        Integer numValueOf2 = Integer.valueOf(mediaEntity3.getContentType());
                        c15656x1.m14991t();
                        c15656x1.f53081T = numValueOf2;
                        EnumC12444i0 enumC12444i0M16367a = EnumC12444i0.m16367a(mediaEntity3);
                        c15656x1.m14991t();
                        c15656x1.f53077H = enumC12444i0M16367a;
                        String imageUrl = mediaEntity3.getImageUrl();
                        c15656x1.m14991t();
                        c15656x1.f53087x = imageUrl;
                        c15656x1.m14991t();
                        c15656x1.f53082U = fM15434e;
                        String title = mediaEntity3.getTitle();
                        c15656x1.m14991t();
                        c15656x1.f53078L = title;
                        c15656x1.m14991t();
                        c15656x1.f53079M = strM15435f;
                        c15656x1.m14991t();
                        c15656x1.f53080Q = strM15432c;
                        EnumC12444i0 enumC12444i0M16367a2 = EnumC12444i0.m16367a(mediaEntity3);
                        c15656x1.m14991t();
                        c15656x1.f53077H = enumC12444i0M16367a2;
                        boolean zIsExplicit = mediaEntity3.isExplicit();
                        c15656x1.m14991t();
                        c15656x1.f53083V = zIsExplicit;
                        boolean zM15436g = C10746b.c.m15436g(mediaEntity3);
                        c15656x1.m14991t();
                        c15656x1.f53084W = zM15436g;
                        C7709Z c7709z = new C7709Z(mediaEntity3, this, c11950t0M10219l);
                        c15656x1.m14991t();
                        c15656x1.f53085k = c7709z;
                        C7711a0 c7711a0 = new C7711a0(this, mediaEntity3);
                        c15656x1.m14991t();
                        c15656x1.f53086l = c7711a0;
                    } else {
                        editorialElement = editorialElement2;
                        mediaEntity3.getTitle();
                        c15656x1 = null;
                    }
                    if (c15656x1 != null) {
                        arrayList.add(c15656x1);
                    }
                    i13++;
                    str2 = str;
                    length = length;
                    editorialElement2 = editorialElement;
                    entities = entities;
                    numValueOf = numValueOf;
                }
                c10150a.m14684F(arrayList);
                multiRoomEpoxyController.add(c10150a);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m10226i(MediaEntity mediaEntity, MultiRoomEpoxyController multiRoomEpoxyController, String str) {
        C10561F1 c10561f1;
        MediaEntity mediaEntity2;
        Relationship relationship;
        MediaEntity mediaEntity3 = mediaEntity;
        Map<String, Relationship> relationships = mediaEntity3.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship = relationships.get("contents")) == null) ? null : relationship.getEntities();
        Integer numValueOf = (entities == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities)) == null) ? null : Integer.valueOf(mediaEntity2.getContentType());
        ActivityC18198i activityC18198i = this.f26400a;
        int integer = (numValueOf != null && numValueOf.intValue() == 4) ? activityC18198i.getResources().getInteger(R.integer.grid_a_column_count) : this.f26402c;
        C11950t0 c11950t0M10219l = m10219l(activityC18198i, mediaEntity3);
        m10222d((EditorialElement) mediaEntity3, c11950t0M10219l, integer, multiRoomEpoxyController);
        if (entities != null) {
            C7733l0 c7733l0 = new C7733l0(this);
            c7733l0.m14988p("element:" + mediaEntity3.getId() + ":carousel");
            c7733l0.m14685G((float) integer);
            c7733l0.m14690L(this.f26409j);
            int dimensionPixelSize = activityC18198i.getResources().getDimensionPixelSize(R.dimen.standard_swoosh_margin_top);
            int dimensionPixelSize2 = activityC18198i.getResources().getDimensionPixelSize(R.dimen.editorial_grouping_swoosh_margin_bottom);
            int i10 = this.f26408i;
            int i11 = this.f26407h;
            c7733l0.m14689K(new Carousel.C10380b(i11, dimensionPixelSize, i11, dimensionPixelSize2, i10));
            c7733l0.m14683E(mediaEntity3.getId());
            c7733l0.m14686H(new C0953M(6));
            c7733l0.m14688J(new C0514b(8));
            mediaEntity3.getId();
            mediaEntity3.getTitle();
            ArrayList arrayList = new ArrayList();
            int length = entities.length;
            int i12 = 0;
            while (i12 < length) {
                MediaEntity mediaEntity4 = entities[i12];
                if (mediaEntity4.getAttributes() != null) {
                    String strM15432c = C10746b.c.m15432c(mediaEntity4, str);
                    String strM10228k = m10228k(mediaEntity4, str);
                    c10561f1 = new C10561F1();
                    c10561f1.m14988p("element:" + mediaEntity3.getId() + ":relationship:" + mediaEntity4.getId());
                    String imageUrl = mediaEntity4.getImageUrl();
                    c10561f1.m14991t();
                    c10561f1.f38594Q = imageUrl;
                    float imageAspectRatio = mediaEntity4.getImageAspectRatio();
                    c10561f1.m14991t();
                    c10561f1.f38597x = imageAspectRatio;
                    String title = mediaEntity4.getTitle();
                    c10561f1.m14991t();
                    c10561f1.f38598y = title;
                    int contentType = mediaEntity4.getContentType();
                    c10561f1.m14991t();
                    c10561f1.f38593M = contentType;
                    c10561f1.m14991t();
                    c10561f1.f38591H = strM10228k;
                    c10561f1.m14991t();
                    c10561f1.f38592L = strM15432c;
                    C7729j0 c7729j0 = new C7729j0(mediaEntity4, this, c11950t0M10219l);
                    c10561f1.m14991t();
                    c10561f1.f38595k = c7729j0;
                    C7731k0 c7731k0 = new C7731k0(this, mediaEntity4);
                    c10561f1.m14991t();
                    c10561f1.f38596l = c7731k0;
                } else {
                    mediaEntity4.getTitle();
                    c10561f1 = null;
                }
                if (c10561f1 != null) {
                    arrayList.add(c10561f1);
                }
                i12++;
                mediaEntity3 = mediaEntity;
            }
            c7733l0.m14684F(arrayList);
            multiRoomEpoxyController.add(c7733l0);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: j */
    public final String m10227j(MediaEntity mediaEntity, String str) {
        EditorialNotes editorialNotes;
        EditorialNotes editorialNotes2;
        EditorialNotes editorialNotes3;
        if (this.f26400a.getResources().getBoolean(R.bool.is_tablet)) {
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
        if (C19981l.m26521c(str, "Grid+ShortCopy") && (mediaEntity.getContentType() == 3 || mediaEntity.getContentType() == 5)) {
            return null;
        }
        if (C19981l.m26521c(str, "Exclusive+Copy") && mediaEntity.getContentType() == 2) {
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
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m10228k(MediaEntity mediaEntity, String str) {
        Attributes attributes;
        EditorialNotes editorialNotes;
        Attributes attributes2;
        int contentType;
        EditorialNotes editorialNotes2;
        EditorialNotes editorialNotes3;
        ActivityC18198i activityC18198i = this.f26400a;
        if (activityC18198i.getResources().getBoolean(R.bool.is_tablet)) {
            int contentType2 = mediaEntity.getContentType();
            if (contentType2 != 1 && contentType2 != 2 && contentType2 != 3) {
                if (contentType2 != 4) {
                    if (contentType2 == 9) {
                        Attributes attributes3 = mediaEntity.getAttributes();
                        if (attributes3 != null && (editorialNotes3 = attributes3.getEditorialNotes()) != null) {
                            return editorialNotes3.getShort();
                        }
                    } else if (contentType2 != 14 && contentType2 != 42) {
                        if (str != null) {
                            switch (str.hashCode()) {
                                case -1085510111:
                                    break;
                                case -1082579487:
                                    break;
                                case -604381570:
                                    break;
                                case 2228070:
                                    break;
                                default:
                                    return mediaEntity.getSubtitle();
                            }
                        }
                        return null;
                    }
                } else if (!C19981l.m26521c(str, "Grid")) {
                    if (!C19981l.m26521c(str, "Grid+ShortCopy")) {
                        return mediaEntity.getSubtitle();
                    }
                    Attributes attributes4 = mediaEntity.getAttributes();
                    if (attributes4 != null && (editorialNotes2 = attributes4.getEditorialNotes()) != null) {
                        return editorialNotes2.getShort();
                    }
                }
            }
            return mediaEntity.getSubtitle();
        }
        int contentType3 = mediaEntity.getContentType();
        if (contentType3 != 9) {
            if (contentType3 == 27) {
                attributes2 = mediaEntity.getAttributes();
                if (attributes2 != null) {
                    return attributes2.getArtistName();
                }
            } else if (contentType3 != 33) {
                if (contentType3 != 42) {
                    if (str != null) {
                        switch (str.hashCode()) {
                            case -1085510111:
                                if (str.equals("Default")) {
                                    contentType = mediaEntity.getContentType();
                                    if (contentType != 1) {
                                        if (contentType != 2) {
                                            if (contentType != 3) {
                                                if (contentType != 4) {
                                                    if (contentType != 5) {
                                                        if (contentType != 14) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            case -1082579487:
                                if (str.equals("SmallStack")) {
                                    contentType = mediaEntity.getContentType();
                                    if (contentType != 1) {
                                        if (contentType != 2) {
                                            if (contentType != 3) {
                                                if (contentType != 4) {
                                                    if (contentType != 5) {
                                                        if (contentType != 14) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            case -604381570:
                                if (str.equals("Exclusive")) {
                                    contentType = mediaEntity.getContentType();
                                    if (contentType != 1) {
                                        if (contentType != 2) {
                                            if (contentType != 3) {
                                                if (contentType != 4) {
                                                    if (contentType != 5) {
                                                        if (contentType != 14) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            case 2228070:
                                if (str.equals("Grid")) {
                                    contentType = mediaEntity.getContentType();
                                    if (contentType != 1) {
                                        if (contentType != 2) {
                                            if (contentType != 3) {
                                                if (contentType != 4) {
                                                    if (contentType != 5) {
                                                        if (contentType != 14) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                        }
                    } else {
                        contentType = mediaEntity.getContentType();
                        if (contentType != 1) {
                            if (contentType != 2) {
                                if (contentType != 3) {
                                    if (contentType != 4) {
                                        if (contentType != 5) {
                                            if (contentType != 14) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return mediaEntity.getSubtitle();
                }
                attributes2 = mediaEntity.getAttributes();
                if (attributes2 != null) {
                    return attributes2.getArtistName();
                }
            } else if (!C19981l.m26521c(str, "Grid")) {
                return C10746b.c.m15435f(mediaEntity, activityC18198i, Integer.valueOf(mediaEntity.getContentType()), str);
            }
        } else if (!C19981l.m26521c(str, "Grid+ShortCopy") && !C19981l.m26521c(str, "Grid") && (attributes = mediaEntity.getAttributes()) != null && (editorialNotes = attributes.getEditorialNotes()) != null) {
            return editorialNotes.getShort();
        }
        return null;
    }
}
