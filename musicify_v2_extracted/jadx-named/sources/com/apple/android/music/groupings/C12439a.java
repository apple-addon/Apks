package com.apple.android.music.groupings;

import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p485X8.C7739o0;
import p485X8.InterfaceC7737n0;

/* JADX INFO: renamed from: com.apple.android.music.groupings.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12439a {

    /* JADX INFO: renamed from: a */
    public static final a f44494a = new a();

    /* JADX INFO: renamed from: com.apple.android.music.groupings.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:33:0x006d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:34:0x006f  */
        /* JADX WARN: Code duplicated, block: B:36:0x007b  */
        /* JADX WARN: Code duplicated, block: B:39:0x0085  */
        /* JADX WARN: Code duplicated, block: B:40:0x008a  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static void m16365a(MediaEntity mediaEntity, InterfaceC7737n0 filter, MutableLiveData resultNotifier, MutableLiveData mutableLiveData, String tabName, String pageName) {
            String str;
            String url;
            Attributes attributes;
            String name;
            MediaEntity[] entities;
            MediaEntity mediaEntity2;
            Map<String, Relationship> relationships;
            MediaEntity[] entities2;
            C7739o0 c7739o0;
            C7739o0 c7739o1;
            C7739o0 c7739o2;
            C19981l.m26525g(filter, "filter");
            C19981l.m26525g(resultNotifier, "resultNotifier");
            C19981l.m26525g(tabName, "tabName");
            C19981l.m26525g(pageName, "pageName");
            if (mediaEntity != null) {
                if (C19981l.m26521c(mediaEntity.getId(), (mutableLiveData == null || (c7739o2 = (C7739o0) mutableLiveData.getValue()) == null) ? null : c7739o2.f26419a)) {
                    String url2 = mediaEntity.getUrl();
                    if (url2 == null) {
                        url2 = mediaEntity.getHref();
                    }
                    if (C19981l.m26521c(url2, (mutableLiveData == null || (c7739o1 = (C7739o0) mutableLiveData.getValue()) == null) ? null : c7739o1.f26420b)) {
                        Attributes attributes2 = mediaEntity.getAttributes();
                        if (!C19981l.m26521c(attributes2 != null ? attributes2.getName() : null, (mutableLiveData == null || (c7739o0 = (C7739o0) mutableLiveData.getValue()) == null) ? null : c7739o0.f26421c)) {
                            if (mutableLiveData != null) {
                                String id2 = mediaEntity.getId();
                                url = mediaEntity.getUrl();
                                if (url == null) {
                                    url = mediaEntity.getHref();
                                }
                                attributes = mediaEntity.getAttributes();
                                if (attributes != null) {
                                    name = attributes.getName();
                                } else {
                                    name = null;
                                }
                                mutableLiveData.postValue(new C7739o0(id2, url, name));
                            }
                        }
                    } else if (mutableLiveData != null) {
                        String id3 = mediaEntity.getId();
                        url = mediaEntity.getUrl();
                        if (url == null) {
                            url = mediaEntity.getHref();
                        }
                        attributes = mediaEntity.getAttributes();
                        if (attributes != null) {
                            name = attributes.getName();
                        } else {
                            name = null;
                        }
                        mutableLiveData.postValue(new C7739o0(id3, url, name));
                    }
                } else if (mutableLiveData != null) {
                    String id4 = mediaEntity.getId();
                    url = mediaEntity.getUrl();
                    if (url == null) {
                        url = mediaEntity.getHref();
                    }
                    attributes = mediaEntity.getAttributes();
                    if (attributes != null) {
                        name = attributes.getName();
                    } else {
                        name = null;
                    }
                    mutableLiveData.postValue(new C7739o0(id4, url, name));
                }
                Map<String, Relationship> relationships2 = mediaEntity.getRelationships();
                if (relationships2 != null) {
                    Relationship relationship = relationships2.get(Grouping.Relationship.TABS);
                    if (relationship == null || (entities = relationship.getEntities()) == null || (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities)) == null || (relationships = mediaEntity2.getRelationships()) == null) {
                        a aVar = C12439a.f44494a;
                        str = "No relationships found in the (" + tabName + ") tab. Server response: " + relationships2;
                    } else {
                        Relationship relationship2 = relationships.get("children");
                        if (relationship2 == null || (entities2 = relationship2.getEntities()) == null) {
                            a aVar2 = C12439a.f44494a;
                            str = "No child EditorialElements found in the (" + tabName + ") tab. Server response: " + relationships;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            filter.mo10229a(entities2);
                            for (MediaEntity mediaEntity3 : entities2) {
                                if (mediaEntity3 instanceof EditorialElement) {
                                    EditorialElement editorialElement = (EditorialElement) mediaEntity3;
                                    String kind = editorialElement.getKind();
                                    if (kind == null) {
                                        a aVar3 = C12439a.f44494a;
                                        editorialElement.getKind();
                                    } else if (!filter.isValidFcKind(Integer.parseInt(kind))) {
                                        a aVar4 = C12439a.f44494a;
                                    } else if (editorialElement.shouldExclude()) {
                                        a aVar5 = C12439a.f44494a;
                                    } else {
                                        arrayList.add(mediaEntity3);
                                    }
                                } else {
                                    a aVar6 = C12439a.f44494a;
                                    C19965G.f64588a.mo26494b(EditorialElement.class).mo26515i();
                                    Objects.toString(mediaEntity3);
                                }
                            }
                            a aVar7 = C12439a.f44494a;
                            arrayList.size();
                            resultNotifier.postValue(new C11590T0(EnumC11592U0.SUCCESS, arrayList, null));
                            str = null;
                        }
                    }
                } else {
                    a aVar8 = C12439a.f44494a;
                    str = "No relationships found in " + pageName + " - Main grouping. Server response: " + mediaEntity;
                }
            } else {
                str = "No root grouping found in " + pageName + " response. Server response: " + mediaEntity;
            }
            if (str != null) {
                Exception exc = new Exception(str);
                a aVar9 = C12439a.f44494a;
                exc.getMessage();
                resultNotifier.postValue(new C11590T0(EnumC11592U0.FAIL, null, exc));
            }
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m16366b(a aVar, MediaEntity mediaEntity, InterfaceC7737n0 interfaceC7737n0, MutableLiveData mutableLiveData, MutableLiveData mutableLiveData2, int i10) {
            String str = (i10 & 32) != 0 ? "the" : "Grouping";
            aVar.getClass();
            m16365a(mediaEntity, interfaceC7737n0, mutableLiveData, mutableLiveData2, "", str);
        }
    }
}
