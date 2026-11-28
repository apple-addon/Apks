package com.apple.android.music.metrics;

import F.C1093a;
import Fa.g;
import Fa.l;
import Fa.n;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.J;
import com.apple.android.music.R;
import com.apple.android.music.Y0;
import com.apple.android.music.common.SnappyGridLayoutManager;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends N8.d {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // N8.d
    public final ArrayList c() {
        int iF1;
        int iE1;
        MediaEntity mediaEntity;
        Object tag;
        N8.c cVar;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f13254c;
        C1093a c1093a = this.f13252a;
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                N8.c cVar2 = (N8.c) c1093a.get((String) it.next());
                if (cVar2 != null) {
                    arrayList2.add(cVar2);
                }
            }
        } else {
            for (RecyclerView recyclerView : this.f13253b) {
                RecyclerView.n layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof SnappyGridLayoutManager) {
                    SnappyGridLayoutManager snappyGridLayoutManager = (SnappyGridLayoutManager) layoutManager;
                    iE1 = snappyGridLayoutManager.f40655Q;
                    iF1 = iE1 == 0 ? 0 : Math.min(iE1 + 1, snappyGridLayoutManager.T() - 1);
                } else if (layoutManager instanceof LinearLayoutManager) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    iE1 = linearLayoutManager.e1();
                    iF1 = linearLayoutManager.f1();
                } else {
                    iF1 = -1;
                    iE1 = -1;
                }
                if (iE1 != -1 && iF1 != -1) {
                    while (iE1 <= iF1) {
                        RecyclerView.D dJ = recyclerView.J(iE1);
                        if (dJ instanceof Z6.d.b) {
                            Iterator it2 = ((Z6.d.b) dJ).f28220v.iterator();
                            while (it2.hasNext()) {
                                N8.c cVar3 = (N8.c) c1093a.get((String) it2.next());
                                if (cVar3 != null) {
                                    arrayList2.add(cVar3);
                                }
                            }
                        }
                        if (dJ instanceof J) {
                            J j10 = (J) dJ;
                            j10.s();
                            String string = null;
                            arrayList = null;
                            ArrayList arrayList4 = null;
                            string = null;
                            string = null;
                            if (j10.f37401u instanceof l) {
                                j10.s();
                                mediaEntity = ((l) j10.f37401u).f4190x;
                            } else {
                                mediaEntity = null;
                            }
                            j10.s();
                            if (j10.f37401u instanceof g) {
                                j10.s();
                                mediaEntity = ((g) j10.f37401u).f4171x;
                            }
                            j10.s();
                            if (j10.f37401u instanceof n) {
                                j10.s();
                                mediaEntity = ((n) j10.f37401u).f4200x;
                            }
                            j10.s();
                            if (j10.f37401u instanceof Fa.e) {
                                j10.s();
                                mediaEntity = ((Fa.e) j10.f37401u).f4160k;
                            }
                            j10.s();
                            if (j10.f37401u instanceof Y0) {
                                j10.s();
                                Y0 y10 = (Y0) j10.f37401u;
                                if (y10 != null && (arrayList = y10.f38261y) != null) {
                                    arrayList4 = new ArrayList();
                                    Iterator it3 = arrayList.iterator();
                                    while (it3.hasNext()) {
                                        N8.c cVarE = e((String) it3.next());
                                        if (cVarE != null) {
                                            arrayList4.add(cVarE);
                                        }
                                    }
                                }
                                if (arrayList4 != null) {
                                    arrayList2.addAll(arrayList4);
                                }
                            } else {
                                if (mediaEntity != null) {
                                    string = mediaEntity instanceof Search2Hint ? ((Search2Hint) mediaEntity).getDisplayTerm() : mediaEntity.getId();
                                } else {
                                    j10.s();
                                    if (j10.w instanceof AbstractC3235l.a) {
                                        j10.s();
                                        ViewDataBinding viewDataBinding = ((AbstractC3235l.a) j10.w).f37500a;
                                        if (viewDataBinding != null && (tag = viewDataBinding.f30564d.getTag(R.id.media_entity_id)) != null) {
                                            string = tag.toString();
                                        }
                                    } else {
                                        j10.s();
                                        if (j10.f37401u instanceof p054c8.a) {
                                            j10.s();
                                            string = ((p054c8.a) j10.f37401u).f36608H;
                                        }
                                    }
                                }
                                if (string != null && (cVar = (N8.c) c1093a.get(string)) != null) {
                                    if (cVar.f13231u) {
                                        cVar.f13212a = "libraryItem";
                                    }
                                    arrayList2.add(cVar);
                                }
                            }
                        }
                        iE1++;
                    }
                }
            }
        }
        return arrayList2;
    }
}
